export {};

interface LibraryItem {
    id: number;
    title: string;
    author: string;
    copies: number;
    isbn?: string;
}

// Derived types

// Omit: Exclude id because the program assigns it
type NewItem = Omit<LibraryItem, "id">;

// Partial: Make all NewItem properties optional
type ItemUpdate = Partial<NewItem>;

// Pick: Keep only title and author
type ItemSummary = Pick<LibraryItem, "title" | "author">;

// Required + Readonly: Make all properties mandatory and read-only
type CatalogRecord = Readonly<Required<LibraryItem>>;

// Loan tuple type
type Loan = [itemId: number, borrower: string, days: number];

const inventory: LibraryItem[] = [];
let nextId = 1;

// Add an item
function addItem(item: NewItem): LibraryItem {
    const newItem: LibraryItem = {
        id: nextId++,
        ...item
    };

    inventory.push(newItem);
    return newItem;
}

// Update an item
function updateItem(id: number, changes: ItemUpdate): void {
    const item = inventory.find(item => item.id === id);

    if (item) {
        Object.assign(item, changes);
    }
}

// Generic function to get a property value
function getField<K extends keyof LibraryItem>(
    item: LibraryItem,
    key: K
): LibraryItem[K] {
    return item[key];
}

// Add items
addItem({
    title: "Clean Code",
    author: "Robert C. Martin",
    copies: 3
});

addItem({
    title: "Refactoring",
    author: "Martin Fowler",
    copies: 2
});

// Print inventory
console.log("Inventory:");

inventory.forEach(item => {
    console.log(
        `${item.id}. ${item.title} by ${item.author} (${item.copies} copies)`
    );
});

console.log("");

// Update copies of the second book
updateItem(2, { copies: 5 });

console.log(
    `Updated copies of "Refactoring": ${getField(inventory[1], "copies")}`
);

console.log("");

// Create loans
const loans: Loan[] = [
    [1, "Amit", 14],
    [2, "Priya", 7]
];

// Print loans using destructuring
console.log("Loans:");

loans.forEach(([itemId, borrower, days]) => {
    const item = inventory.find(item => item.id === itemId);

    if (item) {
        console.log(
            `${borrower} borrowed "${item.title}" for ${days} days`
        );
    }
});

console.log("");

// Create a read-only catalog record
const secondBook = inventory[1];

const catalogRecord: CatalogRecord = {
    id: secondBook.id,
    title: secondBook.title,
    author: secondBook.author,
    copies: secondBook.copies,
    isbn: secondBook.isbn ?? "N/A"
};

// Print catalog record
console.log(
    `Catalog Record: ${catalogRecord.id} | ${catalogRecord.title} | ISBN: ${catalogRecord.isbn}`
);