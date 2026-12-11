// Get HTML elements
const userIdInput = document.getElementById("userId");
const dashboardBtn = document.getElementById("dashboardBtn");
const loading = document.getElementById("loading");
const result = document.getElementById("result");


// Dashboard function using Promise.all()
async function showDashboard(id) {

    result.textContent = "";
    loading.textContent = "Loading dashboard...";

    try {

        // Start timer for parallel requests
        console.time("Parallel Requests");

        // Fetch all three resources simultaneously
        const [userRes, postsRes, todosRes] = await Promise.all([

            fetch(`https://jsonplaceholder.typicode.com/users/${id}`),

            fetch(`https://jsonplaceholder.typicode.com/posts?userId=${id}`),

            fetch(`https://jsonplaceholder.typicode.com/todos?userId=${id}`)

        ]);

        // Check all HTTP responses
        if (!userRes.ok || !postsRes.ok || !todosRes.ok) {
            throw new Error("One or more requests failed");
        }

        // Convert all responses into JSON
        const [user, posts, todos] = await Promise.all([

            userRes.json(),
            postsRes.json(),
            todosRes.json()

        ]);

        // End parallel timer
        console.timeEnd("Parallel Requests");


        // Calculate completed todos using filter()
        const completedTodos = todos.filter(todo => {
            return todo.completed === true;
        });

        const totalTodos = todos.length;
        const completedCount = completedTodos.length;


        // Display user information
        const userHeading = document.createElement("h3");

        userHeading.textContent = "User: " + user.name;

        result.appendChild(userHeading);


        const company = document.createElement("p");

        company.textContent = "Company: " + user.company.name;

        result.appendChild(company);


        // Display number of posts
        const postHeading = document.createElement("h3");

        postHeading.textContent = "Total Posts: " + posts.length;

        result.appendChild(postHeading);


        // Display first three post titles
        const postTitle = document.createElement("h4");

        postTitle.textContent = "First Three Posts:";

        result.appendChild(postTitle);


        posts.slice(0, 3).forEach(post => {

            const p = document.createElement("p");

            p.textContent = post.title;

            result.appendChild(p);

        });


        // Display todos
        const todoHeading = document.createElement("h3");

        todoHeading.textContent =
            "Todos: " + completedCount + " of " + totalTodos + " completed";

        result.appendChild(todoHeading);


        console.log("User:", user);
        console.log("Posts:", posts);
        console.log("Todos:", todos);

        console.log(
            completedCount + " of " + totalTodos + " todos completed"
        );


    } catch (error) {

        console.log("Dashboard Error:", error.message);

        result.textContent = "Failed to load dashboard: " + error.message;

    } finally {

        loading.textContent = "";

    }

}


// Function to compare sequential requests
async function sequentialRequests(id) {

    console.time("Sequential Requests");

    try {

        // First request
        const userRes = await fetch(
            `https://jsonplaceholder.typicode.com/users/${id}`
        );

        if (!userRes.ok) {
            throw new Error("User request failed: " + userRes.status);
        }

        const user = await userRes.json();


        // Second request
        const postsRes = await fetch(
            `https://jsonplaceholder.typicode.com/posts?userId=${id}`
        );

        if (!postsRes.ok) {
            throw new Error("Posts request failed: " + postsRes.status);
        }

        const posts = await postsRes.json();


        // Third request
        const todosRes = await fetch(
            `https://jsonplaceholder.typicode.com/todos?userId=${id}`
        );

        if (!todosRes.ok) {
            throw new Error("Todos request failed: " + todosRes.status);
        }

        const todos = await todosRes.json();

        console.log("Sequential User:", user);
        console.log("Sequential Posts:", posts.length);
        console.log("Sequential Todos:", todos.length);

    } catch (error) {

        console.log("Sequential Error:", error.message);

    } finally {

        console.timeEnd("Sequential Requests");

    }

}


// Button click event
dashboardBtn.addEventListener("click", async () => {

    const id = Number(userIdInput.value);

    // Validate user ID
    if (!Number.isInteger(id) || id < 1 || id > 10) {

        result.textContent = "Please enter a user ID between 1 and 10";

        return;
    }

    // Run parallel requests first
    await showDashboard(id);

    // Run sequential requests for comparison
    await sequentialRequests(id);

});


/*
Explanation:

Promise.all() starts all three fetch requests together.

Sequential requests:
Request 1 -> Request 2 -> Request 3

Parallel requests:
Request 1
Request 2     All start together
Request 3

The parallel approach is generally faster because
the requests do not wait for one another.

console.time() and console.timeEnd() display the
actual execution time in milliseconds.

The exact timings depend on internet speed, server
response time, and browser caching.
*/