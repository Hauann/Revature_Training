// Get HTML elements
const postIdInput = document.getElementById("postId");
const loadBtn = document.getElementById("loadBtn");
const multipleBtn = document.getElementById("multipleBtn");
const loading = document.getElementById("loading");
const result = document.getElementById("result");

// Function using async/await
async function getPostAsync(id) {

    result.textContent = "";
    loading.textContent = "Loading...";

    try {

        // Fetch post from API
        const res = await fetch(
            `https://jsonplaceholder.typicode.com/posts/${id}`
        );

        // Check HTTP response
        if (!res.ok) {
            throw new Error("HTTP Error: " + res.status);
        }

        // Convert response into JSON
        const post = await res.json();

        // Display title
        const title = document.createElement("h3");
        title.textContent = post.title;

        // Display body
        const body = document.createElement("p");
        body.textContent = post.body;

        result.appendChild(title);
        result.appendChild(body);

        console.log("Post:", post);

    } catch (error) {

        if (error.message.includes("404")) {
            result.textContent = "Post not found (404)";
        } else {
            result.textContent = "Error: " + error.message;
        }

        console.log(error.message);

    } finally {

        // Always hide loading message
        loading.textContent = "";

    }
}


// Function to load posts sequentially
async function loadMultiplePosts() {

    try {

        // Clear previous results
        result.textContent = "";

        for (let id of [1, 2, 3]) {

            // Wait for each request before starting the next
            const res = await fetch(
                `https://jsonplaceholder.typicode.com/posts/${id}`
            );

            if (!res.ok) {
                throw new Error("HTTP Error: " + res.status);
            }

            const post = await res.json();

            // Print each title as it arrives
            console.log("Post " + id + ":", post.title);

            const title = document.createElement("p");
            title.textContent = "Post " + id + ": " + post.title;

            result.appendChild(title);

        }

    } catch (error) {

        console.log("Error:", error.message);
        result.textContent = "Error: " + error.message;

    }

}


// Button event for single post
loadBtn.addEventListener("click", () => {

    const id = postIdInput.value;

    if (id === "") {
        result.textContent = "Please enter a post ID";
        return;
    }

    getPostAsync(id);

});


// Button event for multiple posts
multipleBtn.addEventListener("click", loadMultiplePosts);