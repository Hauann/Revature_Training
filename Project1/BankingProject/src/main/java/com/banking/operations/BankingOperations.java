package com.banking.operations;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.UUID;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.sql.Timestamp;

import com.banking.BankOperations;
import com.banking.database.DBConnection;
import com.banking.model.Customer;
import com.banking.model.Account;
import com.banking.model.SavingsAccount;
import com.banking.model.CurrentAccount;
import com.banking.model.Transaction;
import com.banking.exception.InvalidAccountException;
import com.banking.exception.InsufficientBalanceException;

public class BankingOperations implements BankOperations {

	@Override
	public Customer createCustomer(
	        String customerName,
	        String email,
	        String phone) throws SQLException {

	    String sql = "INSERT INTO customers "
	               + "(customer_name, email, phone) "
	               + "VALUES (?, ?, ?)";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(
	             sql, Statement.RETURN_GENERATED_KEYS)) {

	        pstmt.setString(1, customerName);
	        pstmt.setString(2, email);
	        pstmt.setString(3, phone);

	        int rows = pstmt.executeUpdate();

	        if (rows == 0) {
	            throw new SQLException("Customer creation failed.");
	        }

	        try (ResultSet rs = pstmt.getGeneratedKeys()) {

	            if (rs.next()) {

	                int customerId = rs.getInt(1);

	                return new Customer(
	                    customerId,
	                    customerName,
	                    email,
	                    phone
	                );
	            }
	        }

	        throw new SQLException(
	            "Customer ID could not be generated."
	        );
	    }
	}

	@Override
	public Account createAccount(
	        int customerId,
	        String accountType) throws SQLException {

	    String normalizedType = accountType.trim().toLowerCase();

	    if (!normalizedType.equals("savings")
	            && !normalizedType.equals("current")) {

	        throw new IllegalArgumentException(
	            "Account type must be Savings or Current."
	        );
	    }

	    String checkSql =
	        "SELECT customer_id FROM customers WHERE customer_id = ?";

	    String insertSql =
	        "INSERT INTO accounts "
	        + "(customer_id, account_type, balance, created_date) "
	        + "VALUES (?, ?, ?, ?)";

	    try (Connection conn = DBConnection.getConnection()) {

	        // Verify customer exists
	        try (PreparedStatement checkStmt =
	                conn.prepareStatement(checkSql)) {

	            checkStmt.setInt(1, customerId);

	            try (ResultSet rs = checkStmt.executeQuery()) {

	                if (!rs.next()) {
	                    throw new IllegalArgumentException(
	                        "Customer ID does not exist."
	                    );
	                }
	            }
	        }

	        // Insert account
	        try (PreparedStatement pstmt = conn.prepareStatement(
	                insertSql, Statement.RETURN_GENERATED_KEYS)) {

	            BigDecimal initialBalance = BigDecimal.ZERO;
	            LocalDate today = LocalDate.now();

	            String databaseType =
	                normalizedType.equals("savings")
	                ? "Savings" : "Current";

	            pstmt.setInt(1, customerId);
	            pstmt.setString(2, databaseType);
	            pstmt.setBigDecimal(3, initialBalance);
	            pstmt.setDate(4, Date.valueOf(today));

	            int rows = pstmt.executeUpdate();

	            if (rows == 0) {
	                throw new SQLException("Account creation failed.");
	            }

	            try (ResultSet rs = pstmt.getGeneratedKeys()) {

	                if (rs.next()) {

	                    long accountNumber = rs.getLong(1);

	                    if (normalizedType.equals("savings")) {

	                        return new SavingsAccount(
	                            accountNumber,
	                            customerId,
	                            initialBalance,
	                            today
	                        );

	                    } else {

	                        return new CurrentAccount(
	                            accountNumber,
	                            customerId,
	                            initialBalance,
	                            today
	                        );
	                    }
	                }
	            }
	        }
	    }

	    throw new SQLException(
	        "Account number could not be generated."
	    );
	}
	
	@Override
	public void deposit(
	        long accountNumber,
	        BigDecimal amount)
	        throws SQLException, InvalidAccountException {

	    validateAmount(amount);

	    String updateSql =
	        "UPDATE accounts "
	        + "SET balance = balance + ? "
	        + "WHERE account_number = ?";

	    String transactionSql =
	        "INSERT INTO transactions "
	        + "(account_number, transaction_type, amount, "
	        + "transaction_reference, transaction_direction) "
	        + "VALUES (?, ?, ?, ?, ?)";

	    try (Connection conn = DBConnection.getConnection()) {

	        conn.setAutoCommit(false);

	        try {

	            // Check whether account exists
	            checkAccountExists(conn, accountNumber);

	            // Update account balance
	            try (PreparedStatement pstmt =
	                    conn.prepareStatement(updateSql)) {

	                pstmt.setBigDecimal(1, amount);
	                pstmt.setLong(2, accountNumber);

	                pstmt.executeUpdate();
	            }

	            // Insert transaction record
	            try (PreparedStatement pstmt =
	                    conn.prepareStatement(transactionSql)) {

	                pstmt.setLong(1, accountNumber);
	                pstmt.setString(2, "DEPOSIT");
	                pstmt.setBigDecimal(3, amount);
	                pstmt.setString(4, generateReference("DEP"));
	                pstmt.setString(5, "CREDIT");

	                pstmt.executeUpdate();
	            }

	            conn.commit();

	        } catch (SQLException | InvalidAccountException e) {

	            conn.rollback();
	            throw e;
	        }
	    }
	}
	
	@Override
	public void withdraw(
	        long accountNumber,
	        BigDecimal amount)
	        throws SQLException, InvalidAccountException,
	               InsufficientBalanceException {

	    validateAmount(amount);

	    String selectSql =
	        "SELECT balance FROM accounts "
	        + "WHERE account_number = ? FOR UPDATE";

	    String updateSql =
	        "UPDATE accounts SET balance = balance - ? "
	        + "WHERE account_number = ?";

	    String transactionSql =
	        "INSERT INTO transactions "
	        + "(account_number, transaction_type, amount, "
	        + "transaction_reference, transaction_direction) "
	        + "VALUES (?, ?, ?, ?, ?)";

	    try (Connection conn = DBConnection.getConnection()) {

	        conn.setAutoCommit(false);

	        try {

	            BigDecimal currentBalance;

	            // Retrieve and lock account balance
	            try (PreparedStatement pstmt =
	                    conn.prepareStatement(selectSql)) {

	                pstmt.setLong(1, accountNumber);

	                try (ResultSet rs = pstmt.executeQuery()) {

	                    if (!rs.next()) {
	                        throw new InvalidAccountException(
	                            "Account number does not exist."
	                        );
	                    }

	                    currentBalance = rs.getBigDecimal("balance");
	                }
	            }

	            // Check available balance
	            if (amount.compareTo(currentBalance) > 0) {

	                throw new InsufficientBalanceException(
	                    "Insufficient balance. Available balance: "
	                    + currentBalance
	                );
	            }

	            // Deduct withdrawal amount
	            try (PreparedStatement pstmt =
	                    conn.prepareStatement(updateSql)) {

	                pstmt.setBigDecimal(1, amount);
	                pstmt.setLong(2, accountNumber);

	                pstmt.executeUpdate();
	            }

	            // Insert transaction record
	            try (PreparedStatement pstmt =
	                    conn.prepareStatement(transactionSql)) {

	                pstmt.setLong(1, accountNumber);
	                pstmt.setString(2, "WITHDRAWAL");
	                pstmt.setBigDecimal(3, amount);
	                pstmt.setString(4, generateReference("WDR"));
	                pstmt.setString(5, "DEBIT");

	                pstmt.executeUpdate();
	            }

	            conn.commit();

	        } catch (SQLException | InvalidAccountException
	                 | InsufficientBalanceException e) {

	            conn.rollback();
	            throw e;
	        }
	    }
	}
	
	private void validateAmount(BigDecimal amount) {

	    if (amount == null
	            || amount.compareTo(BigDecimal.ZERO) <= 0) {

	        throw new IllegalArgumentException(
	            "Amount must be greater than zero."
	        );
	    }

	    if (amount.scale() > 2
	            || amount.compareTo(
	                new BigDecimal("9999999999.99")) > 0) {

	        throw new IllegalArgumentException(
	            "Amount exceeds the allowed monetary format."
	        );
	    }
	}
	
	private void checkAccountExists(
	        Connection conn,
	        long accountNumber)
	        throws SQLException, InvalidAccountException {

	    String sql =
	        "SELECT account_number FROM accounts "
	        + "WHERE account_number = ?";

	    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

	        pstmt.setLong(1, accountNumber);

	        try (ResultSet rs = pstmt.executeQuery()) {

	            if (!rs.next()) {

	                throw new InvalidAccountException(
	                    "Account number does not exist."
	                );
	            }
	        }
	    }
	}
	
	private String generateReference(String prefix) {

	    return prefix + "-"
	            + UUID.randomUUID().toString()
	                    .substring(0, 12).toUpperCase();
	}
	
	@Override
	public BigDecimal checkBalance(long accountNumber)
	        throws SQLException, InvalidAccountException {

	    String sql =
	        "SELECT balance FROM accounts WHERE account_number = ?";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {

	        pstmt.setLong(1, accountNumber);

	        try (ResultSet rs = pstmt.executeQuery()) {

	            if (rs.next()) {

	                return rs.getBigDecimal("balance");

	            } else {

	                throw new InvalidAccountException(
	                    "Account number does not exist."
	                );
	            }
	        }
	    }
	}
	
	@Override
	public void transfer(
	        long senderAccount,
	        long receiverAccount,
	        BigDecimal amount)
	        throws SQLException, InvalidAccountException,
	               InsufficientBalanceException {

	    // Validate amount
	    validateAmount(amount);

	    // Validate sender and receiver
	    if (senderAccount == receiverAccount) {
	        throw new IllegalArgumentException(
	            "Sender and receiver accounts must be different."
	        );
	    }

	    String selectSql =
	        "SELECT account_number, balance FROM accounts "
	        + "WHERE account_number IN (?, ?) "
	        + "ORDER BY account_number FOR UPDATE";

	    String debitSql =
	        "UPDATE accounts SET balance = balance - ? "
	        + "WHERE account_number = ?";

	    String creditSql =
	        "UPDATE accounts SET balance = balance + ? "
	        + "WHERE account_number = ?";

	    String transactionSql =
	        "INSERT INTO transactions "
	        + "(account_number, transaction_type, amount, "
	        + "transaction_reference, transaction_direction) "
	        + "VALUES (?, ?, ?, ?, ?)";

	    try (Connection conn = DBConnection.getConnection()) {

	        conn.setAutoCommit(false);

	        try {

	            Map<Long, BigDecimal> balances = new HashMap<>();

	            // Lock both account records and retrieve balances
	            try (PreparedStatement pstmt =
	                    conn.prepareStatement(selectSql)) {

	                pstmt.setLong(1, senderAccount);
	                pstmt.setLong(2, receiverAccount);

	                try (ResultSet rs = pstmt.executeQuery()) {

	                    while (rs.next()) {

	                        balances.put(
	                            rs.getLong("account_number"),
	                            rs.getBigDecimal("balance")
	                        );
	                    }
	                }
	            }

	            // Verify both accounts exist
	            if (!balances.containsKey(senderAccount)) {

	                throw new InvalidAccountException(
	                    "Sender account does not exist."
	                );
	            }

	            if (!balances.containsKey(receiverAccount)) {

	                throw new InvalidAccountException(
	                    "Receiver account does not exist."
	                );
	            }

	            // Check sender balance
	            BigDecimal senderBalance =
	                balances.get(senderAccount);

	            if (amount.compareTo(senderBalance) > 0) {

	                throw new InsufficientBalanceException(
	                    "Insufficient balance. Available balance: "
	                    + senderBalance
	                );
	            }

	            // Deduct money from sender
	            try (PreparedStatement pstmt =
	                    conn.prepareStatement(debitSql)) {

	                pstmt.setBigDecimal(1, amount);
	                pstmt.setLong(2, senderAccount);

	                if (pstmt.executeUpdate() != 1) {
	                    throw new SQLException(
	                        "Sender account update failed."
	                    );
	                }
	            }

	            // Add money to receiver
	            try (PreparedStatement pstmt =
	                    conn.prepareStatement(creditSql)) {

	                pstmt.setBigDecimal(1, amount);
	                pstmt.setLong(2, receiverAccount);

	                if (pstmt.executeUpdate() != 1) {
	                    throw new SQLException(
	                        "Receiver account update failed."
	                    );
	                }
	            }

	            // Generate one shared transfer reference
	            String reference = generateReference("TRF");

	            // Insert sender debit transaction
	            try (PreparedStatement pstmt =
	                    conn.prepareStatement(transactionSql)) {

	                pstmt.setLong(1, senderAccount);
	                pstmt.setString(2, "TRANSFER");
	                pstmt.setBigDecimal(3, amount);
	                pstmt.setString(4, reference);
	                pstmt.setString(5, "DEBIT");

	                pstmt.executeUpdate();
	            }

	            // Insert receiver credit transaction
	            try (PreparedStatement pstmt =
	                    conn.prepareStatement(transactionSql)) {

	                pstmt.setLong(1, receiverAccount);
	                pstmt.setString(2, "TRANSFER");
	                pstmt.setBigDecimal(3, amount);
	                pstmt.setString(4, reference);
	                pstmt.setString(5, "CREDIT");

	                pstmt.executeUpdate();
	            }

	            // Commit all operations together
	            conn.commit();

	        } catch (SQLException | InvalidAccountException
	                 | InsufficientBalanceException e) {

	            conn.rollback();
	            throw e;

	        } catch (RuntimeException e) {

	            conn.rollback();
	            throw e;
	        }
	    }
	}
	
	@Override
	public List<Transaction> getTransactionHistory(
	        long accountNumber)
	        throws SQLException, InvalidAccountException {

	    List<Transaction> transactions = new ArrayList<>();

	    String sql =
	        "SELECT transaction_id, account_number, "
	        + "transaction_type, amount, transaction_reference, "
	        + "transaction_date, transaction_direction "
	        + "FROM transactions "
	        + "WHERE account_number = ? "
	        + "ORDER BY transaction_date DESC, transaction_id DESC";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {

	        // Set account number
	        pstmt.setLong(1, accountNumber);

	        // Verify account exists
	        checkAccountExists(conn, accountNumber);

	        try (ResultSet rs = pstmt.executeQuery()) {

	            while (rs.next()) {

	                Transaction transaction = new Transaction(

	                    rs.getInt("transaction_id"),

	                    rs.getLong("account_number"),

	                    rs.getString("transaction_type"),

	                    rs.getBigDecimal("amount"),

	                    rs.getString("transaction_reference"),

	                    rs.getTimestamp("transaction_date")
	                        .toLocalDateTime(),

	                    rs.getString("transaction_direction")
	                );

	                transactions.add(transaction);
	            }
	        }
	    }

	    return transactions;
	}
	
	@Override
	public Customer getCustomerDetails(int customerId) throws SQLException {

	    String sql = "SELECT customer_id, customer_name, email, phone "
	               + "FROM customers WHERE customer_id = ?";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {

	        pstmt.setInt(1, customerId);

	        try (ResultSet rs = pstmt.executeQuery()) {

	            if (rs.next()) {
	                return new Customer(
	                    rs.getInt("customer_id"),
	                    rs.getString("customer_name"),
	                    rs.getString("email"),
	                    rs.getString("phone")
	                );
	            }
	        }
	    }

	    return null;
	}
}