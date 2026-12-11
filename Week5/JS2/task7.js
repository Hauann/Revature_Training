// Get HTML elements
const postIdInput = document.getElementById("postId");
const loadBtn = document.getElementById("loadBtn");
const result = document.getElementById("result");
const loading = document.getElementById("loading");

// Function to fetch a post
function getPost(id) {

    result.textContent = "";
    loading.textContent = "Loading...";

    fetch(`https://jsonplaceholder.typicode.com/posts/${id}`)

        .then(res => {

            // Check whether the response was successful
            if (!res.ok) {

                throw new Error("HTTP Error: " + res.status);

            }

            return res.json();

        })

        .then(post => {

            // Display post title
            const title = document.createElement("h3");
            title.textContent = post.title;

            // Display post body
            const body = document.createElement("p");
            body.textContent = post.body;

            result.appendChild(title);
            result.appendChild(body);

            console.log(post);

        })

        .catch(error => {

            if (error.message.includes("404")) {

                result.textContent = "Post not found (404)";

            } else {

                result.textContent = "Error: " + error.message;

            }

            console.log(error.message);

        })

        .finally(() => {

            loading.textContent = "";

        });

}

// Button click event
loadBtn.addEventListener("click", () => {

    const id = postIdInput.value;

    if (id === "") {
        result.textContent = "Please enter a post ID";
        return;
    }

    getPost(id);

});

/*
Explanation:

fetch() does not automatically reject its Promise
when the server responds with an HTTP error such as 404.

It rejects mainly for network errors.

Therefore, we must manually check res.ok and throw
an Error when the response is unsuccessful.
*/