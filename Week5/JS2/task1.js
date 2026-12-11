// Create a product object
const product = {
    id: 101,
    name: "Laptop",
    price: 75000,
    inStock: true,
    tags: ["Electronics", "Computer", "Gadgets"],
    createdOn: new Date(),

    // This property will not be included in JSON
    discount: undefined,

    // Methods are also not included in JSON
    getLabel: function() {
        return this.name + " - ₹" + this.price;
    }
};

// Convert JavaScript object into JSON string
const jsonString = JSON.stringify(product);

console.log("JSON String:");
console.log(jsonString);

// Convert JSON string back into JavaScript object
const parsedProduct = JSON.parse(jsonString);

console.log("Parsed Object:");
console.log(parsedProduct);

/*
Explanation:

1. getLabel():
   Functions are not supported in JSON, so this method
   is removed during JSON.stringify().

2. discount:
   Properties with undefined values are omitted from JSON.

3. createdOn:
   Date objects are automatically converted into strings
   using their ISO date format.

   After JSON.parse(), createdOn remains a string,
   not a Date object.
*/