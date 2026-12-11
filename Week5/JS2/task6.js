// Get HTML elements
const loadBtn = document.getElementById("loadBtn");
const result = document.getElementById("result");

// Function to fetch users
function loadUsers() {

    // Display loading message
    result.textContent = "Loading...";

    fetch("https://jsonplaceholder.typicode.com/users")

        .then(response => {

            // Check HTTP response status
            if (!response.ok) {
                throw new Error("Failed to fetch users");
            }

            // Convert response into JSON
            return response.json();

        })

        .then(users => {

            // Clear loading message
            result.textContent = "";

            // Display each user
            users.forEach(user => {

                // Create a card
                const card = document.createElement("div");

                const name = document.createElement("h3");
                name.textContent = user.name;

                const email = document.createElement("p");
                email.textContent = "Email: " + user.email;

                const city = document.createElement("p");
                city.textContent = "City: " + user.address.city;

                // Add elements to card
                card.appendChild(name);
                card.appendChild(email);
                card.appendChild(city);

                // Add card to result div
                result.appendChild(card);

                // Add horizontal separator
                result.appendChild(document.createElement("hr"));

            });

            console.log("Users loaded successfully:", users);

        })

        .catch(error => {

            result.textContent = "Error: " + error.message;

            console.log(error.message);

        });

}

// Button click event
loadBtn.addEventListener("click", loadUsers);