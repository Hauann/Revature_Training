// Function to reverse a string
function reverseString(str) {

    // Initialize an empty string
    let reversed = "";

    // Loop through the string backwards
    for (let i = str.length - 1; i >= 0; i--) {
        reversed = reversed + str[i];
    }

    // Return reversed string
    return reversed;
}

// Call the function
console.log("Original String: hello");
console.log("Reversed String: " + reverseString("hello"));