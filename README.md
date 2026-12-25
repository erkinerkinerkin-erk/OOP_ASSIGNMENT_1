# OOP Assignment 1 — Product Store Management System

## Project Description
This project is a simple Product Store Management System developed in Java.

It allows users to manage products in a store, track product quantities, update prices, apply discounts, and calculate store statistics.

## Classes

### 1. Product
Represents a product in the store.

Main features:
- Unique ID generation using a static variable.
- Product name, price, quantity, and availability.
- Constructor overloading.
- Input validation.
- Getters and setters.
- Sell and restock operations.
- Apply discounts.
- Custom `toString()` method.

### 2. Store
Manages products using an array.

Main features:
- Add products.
- Remove products by ID.
- Search products by ID.
- Count total products.
- Count available products.
- Calculate average product price.
- Handle full and empty stores.

### 3. Main
Demonstrates the functionality of the Product and Store classes.

### 4. StoreTest
Contains tests for product and store functionality, including boundary cases and invalid inputs.

## Technologies
- Java 21
- IntelliJ IDEA

## How to Run
1. Open the project in IntelliJ IDEA.
2. Build the project.
3. Run the `Main` class to see the demonstration.
4. Run the `StoreTest` class to execute tests.

## Testing
The project includes 13 tests covering:
- Product creation and validation.
- Unique IDs.
- Selling and restocking.
- Product availability.
- Adding, searching, and removing products.
- Empty and full store scenarios.
- Invalid input handling.

## Author
[Yerkin Tulepbergen IT-2610]