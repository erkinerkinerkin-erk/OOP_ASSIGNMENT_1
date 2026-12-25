public class StoreTest {
    public static void main(String[] args) {

        Product p1 = new Product("Laptop", 500,5);
        Product p2 = new Product("Mouse", 20, 10);

        if(p1.getName().equals("Laptop") && p1.getPrice() == 500 && p1.getQuantity() == 5) {
            System.out.println("Test 1: PASS");
        } else {
            System.out.println("Test 1: FAIL");
        }

        if (p1.getId() != p2.getId()) {
            System.out.println("Test 2: PASS");
        } else {
            System.out.println("Test 2: FAIL");
        }

        p1.sell(2);

        if (p1.getQuantity() == 3) {
            System.out.println("Test 3: PASS");
        } else {
            System.out.println("Test 3: FAIL");
        }


        p1.restock(5);

        if (p1.getQuantity() == 8) {
            System.out.println("Test 4: PASS");
        } else {
            System.out.println("Test 4: FAIL");
        }

        if (p1.isAvailable()) {
            System.out.println("Test 5: PASS");
        } else {
            System.out.println("Test 5: FAIL");
        }

        // Test 6: Add products to store
        Store store = new Store(5);

        store.addProduct(p1);
        store.addProduct(p2);

        if (store.getTotalProducts() == 2) {
            System.out.println("Test 6: PASS");
        } else {
            System.out.println("Test 6: FAIL");
        }

        // Test 7: Find product by ID
        Product found = store.findProductById(p1.getId());

        if (found != null && found.getId() == p1.getId()) {
            System.out.println("Test 7: PASS");
        } else {
            System.out.println("Test 7: FAIL");
        }

        // Test 8: Remove product by ID
        boolean removed = store.removeProduct(p1.getId());

        if (removed && store.getTotalProducts() == 1) {
            System.out.println("Test 8: PASS");
        } else {
            System.out.println("Test 8: FAIL");
        }

        // Test 9: Reject negative price
        try {
            Product invalid = new Product("Phone", -100, 5);
            System.out.println("Test 9: FAIL");
        } catch (IllegalArgumentException e) {
            System.out.println("Test 9: PASS");
        }

        // boundary: quantity 0
        check("quantity 0 is accepted", new Product("Pen", 1, 0).getQuantity() == 0);

        // boundary: empty store
        Store empty = new Store(1);
        check("remove from empty store", !empty.removeProduct(999));

        // boundary: full store
        empty.addProduct(p2);
        try {
            empty.addProduct(p2);
            check("full store rejects add", false);
        } catch (IllegalStateException e) {
            check("full store rejects add", true);
        }

        // invalid: empty name
        try {
            new Product("", 10, 1);
            check("empty name is rejected", false);
        } catch (IllegalArgumentException e) {
            check("empty name is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
