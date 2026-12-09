// Function to calculate factorial
function factorial(n) {

    // Factorial is not defined for negative integers
    if (!Number.isInteger(n) || n < 0) {
        return "Invalid input";
    }

    // Initialize factorial
    let result = 1;

    // Multiply numbers from 1 to n
    for (let i = 1; i <= n; i++) {
        result = result * i;
    }

    // Return factorial result
    return result;
}

// Call the function
console.log("Factorial of 5: " + factorial(5));