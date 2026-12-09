// Function to count vowels
function countVowels(str) {

    // Convert string to lowercase
    str = str.toLowerCase();

    // Initialize vowel counter
    let count = 0;

    // Loop through each character
    for (let i = 0; i < str.length; i++) {

        // Check whether character is a vowel
        if (
            str[i] === 'a' ||
            str[i] === 'e' ||
            str[i] === 'i' ||
            str[i] === 'o' ||
            str[i] === 'u'
        ) {
            count++;
        }
    }

    // Return total vowels
    return count;
}

// Call the function
console.log("Number of vowels: " + countVowels("Hello World"));