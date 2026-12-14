export {};

class Book {
    title: string;
    author: string;

    constructor(title: string, author: string) {
        this.title = title;
        this.author = author;
    }

    getInfo(): string {
        return this.title + " by " + this.author;
    }
}

let book1 = new Book("TypeScript Basics", "Asha");

console.log("Task 1");

console.log(book1.getInfo());

console.log("Task 2");

class LibraryMember {
    readonly memberId: string;
    private borrowedCount: number = 0;

    constructor(memberId: string) {
        this.memberId = memberId;
    }

    borrow(): void {
        if (this.borrowedCount >= 3) {
            console.log("Limit reached: you can borrow only 3 books");
        } else {
            this.borrowedCount++;
        }
    }

    getBorrowedCount(): number {
        return this.borrowedCount;
    }
}

let member1 = new LibraryMember("M-101");

member1.borrow();
member1.borrow();
member1.borrow();
member1.borrow();

console.log(member1.memberId + " has borrowed " + member1.getBorrowedCount());

// Show readonly error
// member1.memberId = "M-102"; 
// Error: Cannot assign to 'memberId' because it is a read-only property.

// Show private access error
// console.log(member1.borrowedCount);
// Error: Property 'borrowedCount' is private and only accessible within class 'LibraryMember'.

class Laptop {

    constructor(public brand: string, private price: number) {
    }

    priceAfterDiscount(percent: number): number {
        return this.price - (this.price * percent / 100);
    }
}

let laptop1 = new Laptop("Dell", 50000);

console.log("Task 3");

console.log(
    laptop1.brand + " after 10% discount: " +
    laptop1.priceAfterDiscount(10)
);

console.log("Task 4");

class Result {
    private _score: number = 0;

    set score(value: number) {
        if (value < 0 || value > 100) {
            console.log("Invalid score: " + value);
        } else {
            this._score = value;
        }
    }

    get grade(): string {
        if (this._score >= 90) {
            return "A";
        } else if (this._score >= 75) {
            return "B";
        } else if (this._score >= 50) {
            return "C";
        } else {
            return "F";
        }
    }
}

let result1 = new Result();
result1.score = 120;
result1.score = 82;

console.log("Grade: " + result1.grade);

class IdGenerator {
    static nextId: number = 1;

    static generate(): string {
        let id = "EMP-" + this.nextId;
        this.nextId++;
        return id;
    }
}

console.log("Task 5");

console.log(
    IdGenerator.generate(),
    IdGenerator.generate(),
    IdGenerator.generate()
);

class Employee {
    constructor(public name: string, public salary: number) {
    }

    describe(): string {
        return this.name + " earns ₹" + this.salary;
    }
}

class Manager extends Employee {
    constructor(
        name: string,
        salary: number,
        public teamSize: number
    ) {
        super(name, salary);
    }

    override describe(): string {
        return super.describe() + " and manages " + this.teamSize + " people";
    }
}

let emp1 = new Employee("Ravi", 40000);
let manager1 = new Manager("Meera", 90000, 5);

console.log("Task 6");

console.log(emp1.describe());
console.log(manager1.describe());

abstract class Vehicle {
    constructor(public name: string) {
    }

    abstract wheels(): number;

    info(): string {
        return this.name + " has " + this.wheels() + " wheels";
    }
}

class Car extends Vehicle {
    wheels(): number {
        return 4;
    }
}

class Bike extends Vehicle {
    wheels(): number {
        return 2;
    }
}

let car1 = new Car("Swift");
let bike1 = new Bike("Pulsar");
let vehicles: Vehicle[] = [car1, bike1];

console.log("Task 7");

for (let vehicle of vehicles) {
    console.log(vehicle.info());
}

// Show abstract class error
// let vehicle1 = new Vehicle("Test");
// Error: Cannot create an instance of an abstract class.

interface Payable {
    pay(amount: number): string;
}

class UpiPayment implements Payable {
    constructor(public upiId: string) {
    }

    pay(amount: number): string {
        return "Paid ₹" + amount + " using UPI (" + this.upiId + ")";
    }
}

class CardPayment implements Payable {
    constructor(public lastFourDigits: string) {
    }

    pay(amount: number): string {
        return "Paid ₹" + amount + " using card ending " + this.lastFourDigits;
    }
}

let upi = new UpiPayment("asha@okbank");
let card = new CardPayment("4321");
let payments: Payable[] = [upi, card];

console.log("Task 8");

for (let payment of payments) {
    console.log(payment.pay(500));
}

// Abstract Class:
//    - Can contain both abstract methods and implemented methods (real code).
//    - Can have constructors and properties.
//    - A class can extend only one abstract class.
//
// Interface:
//    - Defines a contract that a class must follow.
//    - Mainly describes properties and method signatures.
//    - A class can implement multiple interfaces.