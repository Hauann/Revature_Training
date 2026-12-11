// Available stock
const stock = {
    pen: 10,
    book: 3,
    bag: 0
};

// Function returning a Promise
function checkStock(item, qty) {

    return new Promise((resolve, reject) => {

        // Simulate a delay of 1 second
        setTimeout(() => {

            if (stock[item] >= qty) {

                resolve(`${qty} ${item}(s) available`);

            } else {

                reject(new Error("Out of stock: " + item));

            }

        }, 1000);

    });
}

console.log("Checking stock...");

// First call
checkStock("pen", 5)

    .then(result => {
        console.log(result);
    })

    .catch(error => {
        console.log(error.message);
    })

    .finally(() => {
        console.log("Stock check complete");
    });


// Second call
checkStock("book", 5)

    .then(result => {
        console.log(result);
    })

    .catch(error => {
        console.log(error.message);
    })

    .finally(() => {
        console.log("Stock check complete");
    });


// Third call
checkStock("bag", 1)

    .then(result => {
        console.log(result);
    })

    .catch(error => {
        console.log(error.message);
    })

    .finally(() => {
        console.log("Stock check complete");
    });

/*
Explanation:

1. "Checking stock..." prints immediately.
2. All three Promises start their 1-second timers.
3. After approximately 1 second, their results are processed.
4. Successful Promises execute then().
5. Failed Promises execute catch().
6. finally() executes after either success or failure.

Because all three requests start together, their results
are processed independently.
*/