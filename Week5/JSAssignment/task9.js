// Create a student object
let student = {

    // Student properties
    name: "John",
    rollNo: 101,
    marks: [85, 90, 80],

    // Method to calculate average marks
    getAverage: function() {

        // Calculate total marks
        let total = 0;

        for (let i = 0; i < this.marks.length; i++) {
            total = total + this.marks[i];
        }

        // Return average
        return total / this.marks.length;
    }
};

// Display student details
console.log("Student Details");
console.log("Name: " + student.name);
console.log("Roll Number: " + student.rollNo);
console.log("Marks: " + student.marks);

// Call getAverage() method
console.log("Average Marks: " + student.getAverage());