public class Main {

    public static void main(String[] args) {

        // Create products
        Product p1 = new Product("Laptop", 500, 5);
        Product p2 = new Product("Mouse", 20, 10);
        Product p3 = new Product("Keyboard", 50, 0);

        // Create store
        Store store = new Store(10);

        // Add products to store
        store.addProduct(p1);
        store.addProduct(p2);
        store.addProduct(p3);

        // Display products
        System.out.println("=== STORE PRODUCTS ===");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        // Test search
        System.out.println("\n=== SEARCH PRODUCT ===");

        Product found = store.findProductById(2);

        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Product not found");
        }

        // Test removal
        System.out.println("\n=== REMOVE PRODUCT ===");

        boolean removed = store.removeProduct(2);

        System.out.println("Product removed: " + removed);
        System.out.println("Total products after removal: " + store.getTotalProducts());

        // Display statistics
        System.out.println("\nTotal products: " + store.getTotalProducts());
        System.out.println("Available products: " + store.getAvailableProducts());
        System.out.println("Average price: " + store.getAveragePrice());

        // Test product behaviour
        System.out.println("\n=== PRODUCT OPERATIONS ===");

        p1.sell(2);
        System.out.println("After selling 2 laptops:");
        System.out.println(p1);

        p3.restock(5);
        System.out.println("\nAfter restocking keyboards:");
        System.out.println(p3);

        p1.applyDiscount(10);
        System.out.println("\nAfter 10% discount:");
        System.out.println(p1);

        // Test setters and getters
        System.out.println("\n=== SETTERS AND GETTERS ===");

        p1.setName("Gaming Laptop");
        p1.setPrice(600);
        p1.setQuantity(4);
        System.out.println("ID: " + p1.getId());
        System.out.println("Name: " + p1.getName());
        System.out.println("Price: " + p1.getPrice());
        System.out.println("Quantity: " + p1.getQuantity());
        System.out.println("Is available: " + p1.isAvailable());

        // Test not found and full store
        System.out.println("\n=== EDGE CASES ===");

        System.out.println("Search ID 99: " + store.findProductById(99));
        System.out.println("Remove ID 99: " + store.removeProduct(99));

        Store smallStore = new Store(1);
        smallStore.addProduct(p1);

        try {
            smallStore.addProduct(p3);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Test exception handling
        System.out.println("\n=== ERROR HANDLING ===");


        try {
            Product invalidProduct = new Product("Phone", -100, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

}