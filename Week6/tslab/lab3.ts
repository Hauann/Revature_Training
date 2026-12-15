export {};

interface Book {
    id: number;
    title: string;
    author: string;
    price: number;
}

// Create Partial utility type
type UpdateBook = Partial<Book>;

// Create original book object
let book: Book = {
    id: 101,
    title: "The Alchemist",
    author: "Paulo Coelho",
    price: 500
};

// Display original price
console.log("Original Book Price:", book.price);

// Create update object
let updateBook: UpdateBook = {
    price: 600
};

// Update the book properties
book = { ...book, ...updateBook };

// Display updated details
console.log("Updated Book Price:", book.price);