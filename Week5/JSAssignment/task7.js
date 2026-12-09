// Declare an array of numbers
let numbers = [12, 5, 8, 21, 3];

// Initialize sum
let sum = 0;

// Calculate sum of all elements
for (let i = 0; i < numbers.length; i++) {
    sum = sum + numbers[i];
}

// Find the largest element
let largest = numbers[0];

for (let i = 1; i < numbers.length; i++) {
    if (numbers[i] > largest) {
        largest = numbers[i];
    }
}

// Filter even numbers into a new array
let evenNumbers = numbers.filter(function(number) {
    return number % 2 === 0;
});

// Display results
console.log("Original Array: ", numbers);
console.log("Sum: ", sum);
console.log("Largest Element: ", largest);
console.log("Even Numbers: ", evenNumbers);