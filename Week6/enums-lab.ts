export {};

enum Direction {
    Up,
    Down,
    Left,
    Right
}

console.log("Task 1");

console.log(Direction.Up);
console.log(Direction.Down);
console.log(Direction.Left);
console.log(Direction.Right);

enum Priority {
    Low = 1,
    Medium,
    High
}

enum HttpStatus {
    OK = 200,
    NotFound = 404,
    ServerError = 500
}

console.log("Task 2");

console.log(Priority.Low);
console.log(Priority.Medium);
console.log(Priority.High);

console.log(HttpStatus.NotFound);

console.log("Task 3");

console.log(Direction[2]);
let savedValue: number = 3;
console.log("Saved value " + savedValue + " means: " + Priority[savedValue]);

function isUrgent(priority: Priority): boolean {
    return priority >= Priority.High;
}

console.log("Task 4");

console.log(isUrgent(Priority.Low));
console.log(isUrgent(Priority.High));

// Show the error
// isUrgent("High");

enum OrderStatus {
    Pending = "PENDING",
    Shipped = "SHIPPED",
    Delivered = "DELIVERED"
}

let status: OrderStatus = OrderStatus.Pending;
status = OrderStatus.Shipped;

console.log("Task 5");

console.log(status);

// Show the error
// status = "SHIPPED";

function getMessage(s: OrderStatus): string {
    switch (s) {
        case OrderStatus.Pending:
            return "Your order is being prepared";

        case OrderStatus.Shipped:
            return "Your order is on the way";

        case OrderStatus.Delivered:
            return "Your order has arrived";
    }
}

console.log("Task 6");

console.log(getMessage(OrderStatus.Shipped));

console.log("Task 7");

console.log(Object.values(OrderStatus));
console.log(Object.keys(Direction));
const directionNames = Object.keys(Direction).filter(
    key => isNaN(Number(key))
);
console.log(directionNames);

function toOrderStatus(input: string): OrderStatus | undefined {

    if (Object.values(OrderStatus).includes(input as OrderStatus)) {
        return input as OrderStatus;
    }

    return undefined;
}

console.log("Task 8");

console.log(toOrderStatus("DELIVERED"));
console.log(toOrderStatus("LOST"));

// Numeric enums are useful when working with numbers,
// comparisons, and reverse mapping.

// String enums are useful when working with readable values,
// such as API responses, database records, and log files.