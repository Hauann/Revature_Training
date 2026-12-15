export {};

interface Vehicle {
    id?: number;
    brand?: string;
    model?: string;
}

// Use Required
type RequiredVehicle = Required<Vehicle>;

// Use Readonly
type ReadonlyVehicle = Readonly<RequiredVehicle>;

// Create vehicle object
let vehicle: ReadonlyVehicle = {
    id: 101,
    brand: "Toyota",
    model: "Innova"
};

// Display vehicle details
console.log("Vehicle ID:", vehicle.id);
console.log("Vehicle Brand:", vehicle.brand);
console.log("Vehicle Model:", vehicle.model);

// Try modifying vehicle brand
// Error: Cannot assign to 'brand' because it is a read-only property.
// vehicle.brand = "Honda";