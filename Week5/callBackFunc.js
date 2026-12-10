// Callback function for addition
function addition(a, b) {
    return a + b;
}

// Callback function for subtraction
function subtraction(a, b) {
    return a - b;
}

// Callback function for multiplication
function multiplication(a, b) {
    return a * b;
}

// Callback function for division
function division(a, b) {
    return a / b;
}

// Higher-Order Function (HOF)
function calculator(a, b, operation) {
    return operation(a, b);
}

// Calling calculator and passing callback functions
console.log("Addition: " + calculator(20, 10, addition));

console.log("Subtraction: " + calculator(20, 10, subtraction));

console.log("Multiplication: " + calculator(20, 10, multiplication));

console.log("Division: " + calculator(20, 10, division));