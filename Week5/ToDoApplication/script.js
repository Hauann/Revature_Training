// Array to store all tasks
let tasks = [];

// Get HTML elements using DOM
const taskInput = document.getElementById("taskInput");
const addBtn = document.getElementById("addBtn");
const taskList = document.getElementById("taskList");
const message = document.getElementById("message");
const clearBtn = document.getElementById("clearBtn");


// Function to display messages
function showMessage(text, type) {

    message.textContent = text;

    message.className = type;
}


// Function to display all tasks
function displayTasks() {

    // Clear existing list
    taskList.innerHTML = "";

    // Loop through tasks array
    tasks.forEach(function(task, index) {

        // Create list item
        const li = document.createElement("li");

        // Create task text
        const span = document.createElement("span");

        span.textContent = task.name;

        // Mark completed tasks
        if (task.completed) {
            span.classList.add("completed");
        }

        // Create complete button
        const completeBtn = document.createElement("button");

        completeBtn.textContent =
            task.completed ? "Undo" : "Complete";

        // Complete / Undo event
        completeBtn.addEventListener("click", function() {

            tasks[index].completed = !tasks[index].completed;

            displayTasks();

            showMessage(
                task.completed
                    ? "Task marked as completed!"
                    : "Task marked as pending!",
                "success"
            );

        });


        // Create delete button
        const deleteBtn = document.createElement("button");

        deleteBtn.textContent = "Delete";

        deleteBtn.classList.add("deleteBtn");

        // Delete event
        deleteBtn.addEventListener("click", function() {

            tasks.splice(index, 1);

            displayTasks();

            showMessage("Task deleted successfully!", "success");

        });


        // Add buttons to list item
        li.appendChild(span);
        li.appendChild(completeBtn);
        li.appendChild(deleteBtn);

        // Add list item to HTML
        taskList.appendChild(li);

    });

}


// Function to add a new task
function addTask() {

    // Get input value
    const taskName = taskInput.value.trim();

    // Validate empty input
    if (taskName === "") {

        showMessage("Please enter a task!", "error");

        return;
    }

    // Validate task length
    if (taskName.length > 25) {

        showMessage(
            "Task cannot exceed 25 characters!",
            "error"
        );

        return;
    }

    // Add task to array
    tasks.push({
        name: taskName,
        completed: false
    });

    // Display updated task list
    displayTasks();

    // Clear input field
    taskInput.value = "";

    // Display success message
    showMessage("Task added successfully!", "success");

}


// Add Task button event listener
addBtn.addEventListener("click", addTask);


// Allow Enter key to add task
taskInput.addEventListener("keypress", function(event) {

    if (event.key === "Enter") {

        addTask();

    }

});


// Clear all tasks
clearBtn.addEventListener("click", function() {

    if (tasks.length === 0) {

        showMessage("There are no tasks to clear!", "error");

        return;
    }

    tasks = [];

    displayTasks();

    showMessage("All tasks cleared successfully!", "success");

});