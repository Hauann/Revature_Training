// Step 1: Login function
function login(username) {

    return new Promise((resolve, reject) => {

        setTimeout(() => {

            if (username === "") {

                reject(new Error("Username cannot be empty"));

            } else {

                const user = {
                    id: 1,
                    name: username
                };

                console.log("Login successful");

                resolve(user);
            }

        }, 500);

    });
}


// Step 2: Get cart function
function getCart(user) {

    return new Promise((resolve, reject) => {

        setTimeout(() => {

            const cart = [
                { item: "Laptop", price: 50000 },
                { item: "Mouse", price: 1000 },
                { item: "Keyboard", price: 2000 }
            ];

            console.log("Cart retrieved for:", user.name);

            resolve(cart);

        }, 500);

    });
}


// Step 3: Place order function
function placeOrder(cart) {

    return new Promise((resolve, reject) => {

        setTimeout(() => {

            const total = cart.reduce((sum, item) => {
                return sum + item.price;
            }, 0);

            const receipt =
                `Order placed successfully! ` +
                `Items: ${cart.length}, Total: ₹${total}`;

            resolve(receipt);

        }, 500);

    });
}


// Run checkout with valid username
console.log("Checkout with valid username:");

login("Asha")

    .then(user => {
        return getCart(user);
    })

    .then(cart => {
        return placeOrder(cart);
    })

    .then(receipt => {
        console.log(receipt);
    })

    .catch(error => {
        console.log("Checkout Error:", error.message);
    });


// Run checkout with empty username
console.log("Checkout with empty username:");

login("")

    .then(user => {
        return getCart(user);
    })

    .then(cart => {
        return placeOrder(cart);
    })

    .then(receipt => {
        console.log(receipt);
    })

    .catch(error => {
        console.log("Checkout Error:", error.message);
    });

/*
Explanation:

Promise chaining allows one operation to depend on
the result of the previous operation.

Valid username:
login() -> getCart() -> placeOrder()

Empty username:
login() -> catch()

When login() rejects, the remaining then() operations
are skipped and catch() handles the error.
*/