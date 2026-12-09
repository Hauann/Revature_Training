// Parent class
class Employee {

    // Constructor to initialize employee properties
    constructor(name, id, salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    // Method to display employee details
    displayDetails() {
        console.log("Employee Details");
        console.log("Name: " + this.name);
        console.log("ID: " + this.id);
        console.log("Salary: " + this.salary);
    }
}

// Child class inherits Employee
class PermanentEmployee extends Employee {

    // Constructor includes additional bonus property
    constructor(name, id, salary, bonus) {

        // Call parent class constructor
        super(name, id, salary);

        // Initialize child class property
        this.bonus = bonus;
    }

    // Override parent class method
    displayDetails() {

        console.log("Permanent Employee Details");
        console.log("Name: " + this.name);
        console.log("ID: " + this.id);
        console.log("Salary: " + this.salary);
        console.log("Bonus: " + this.bonus);

        // Calculate salary including bonus
        let totalSalary = this.salary + this.bonus;

        console.log("Total Salary: " + totalSalary);
    }
}

// Create an Employee object
let employee1 = new Employee("David", 101, 50000);

// Create a PermanentEmployee object
let employee2 = new PermanentEmployee("Sarah", 102, 60000, 10000);

// Display employee details
employee1.displayDetails();

console.log("--------------------");

// Display permanent employee details
employee2.displayDetails();