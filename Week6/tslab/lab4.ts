export {};

interface Customer {
    id: number;
    name: string;
    email: string;
    password: string;
}

// Use Pick
type CustomerContact = Pick<Customer, "name" | "email">;

// Use Omit
type CustomerPublic = Omit<Customer, "password">;

// Create objects
let contactInfo: CustomerContact = {
    name: "Priya",
    email: "priya@gmail.com"
};

let publicInfo: CustomerPublic = {
    id: 101,
    name: "Priya",
    email: "priya@gmail.com"
};

// Display details
console.log("Customer Contact Information:");
console.log("Name:", contactInfo.name);
console.log("Email:", contactInfo.email);

console.log("");

console.log("Customer Public Information:");
console.log("ID:", publicInfo.id);
console.log("Name:", publicInfo.name);
console.log("Email:", publicInfo.email);