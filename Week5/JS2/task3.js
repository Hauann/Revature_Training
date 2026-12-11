// JSON string received from Spring Boot backend
const orderJSON = `{
    "orderId": 1042,
    "customer": {
        "name": "Ravi",
        "city": "Pune"
    },
    "items": [
        {"item": "Pen", "price": 20, "qty": 5},
        {"item": "Book", "price": 350, "qty": 2},
        {"item": "Bag", "price": 900, "qty": 1}
    ]
}`;

// Convert JSON string into JavaScript object
const order = JSON.parse(orderJSON);

// Print customer details
console.log("Customer Name:", order.customer.name);
console.log("Customer City:", order.customer.city);

// Use map() to calculate individual item totals
const itemDetails = order.items.map(item => {

    return `${item.item} × ${item.qty} = ₹${item.price * item.qty}`;

});

// Print item details
console.log("Order Items:");

itemDetails.forEach(item => {
    console.log(item);
});

// Use reduce() to calculate the order total
const total = order.items.reduce((sum, item) => {

    return sum + (item.price * item.qty);

}, 0);

console.log("Order Total: ₹" + total);

// Add status property
order.status = "PLACED";

// Print updated order as formatted JSON
console.log("Updated Order:");

console.log(JSON.stringify(order, null, 2));