// Function to check whether a string is valid JSON
function isValidJSON(text) {

    try {
        // Try converting the string into a JavaScript object
        JSON.parse(text);

        return true;

    } catch (error) {

        // Print the error message
        console.log("Invalid JSON:", text);
        console.log("Error:", error.message);

        return false;
    }
}

// Test 1: Valid JSON
console.log(isValidJSON('{"name": "Asha", "age": 25}'));

// Test 2: Invalid JSON
// Rule: JSON requires double quotes around property names and strings.
console.log(isValidJSON("{'name': 'Asha'}"));

// Test 3: Invalid JSON
// Rule: Trailing commas are not allowed in JSON.
console.log(isValidJSON('{"name": "Asha", "age": 25,}'));

// Test 4: Valid JSON
// JSON supports arrays.
console.log(isValidJSON('[1, 2, 3]'));

// Test 5: Invalid JSON
// Rule: Property names must be enclosed in double quotes.
console.log(isValidJSON('{name: "Asha"}'));