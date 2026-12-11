// Create a new post
const newPost = {
    title: "Learning JavaScript Fetch API",
    body: "This is my first POST request using JavaScript.",
    userId: 1
};

// Send POST request
fetch("https://jsonplaceholder.typicode.com/posts", {

    method: "POST",

    // Specify JSON content type
    headers: {
        "Content-Type": "application/json"
    },

    // Convert JavaScript object into JSON string
    body: JSON.stringify(newPost)

})

.then(res => {

    // Check response status
    if (!res.ok) {
        throw new Error("HTTP Error: " + res.status);
    }

    // Print HTTP status
    console.log("Response Status:", res.status);

    // Convert response into JSON
    return res.json();

})

.then(data => {

    // Print complete server response
    console.log("Created Post:");
    console.log(data);

    // Print assigned ID
    console.log("New Post ID:", data.id);

})

.catch(error => {

    console.log("Error:", error.message);

});

/*
Explanation:

The POST method sends new data to the server.

JSON.stringify() converts the JavaScript object into
a JSON string.

The response status is normally 201 Created,
meaning the server successfully processed the request
and created a resource.

JSONPlaceholder simulates creation; it does not
permanently save the post.
*/