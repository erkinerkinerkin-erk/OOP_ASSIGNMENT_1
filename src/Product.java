public class Product {

    private static int nextId = 1;

    private final int id;
    private String name;
    private double price;
    private int quantity;
    private boolean available;

    //CONSTRUCTORS
    //=======FIRST CONSTRUCTORS=======
    public Product(String name, double price, int quantity){

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }

        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }

        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }

        this.id = nextId++;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.available = quantity > 0;

    }

    // =======SECOND CONSTRUCTORS=======
    public Product(String name, double price) {
        this(name,price,0);
    }

    //=======GETTER=======
    public double getPrice() {
        return price;
    }

    //=======SETTER=======
    public void setPrice(double price) {
        if (price <= 0){
            throw new IllegalArgumentException("Price must be positive");
        }

        this.price = price;
    }

    //=======================================================================
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }

        this.quantity = quantity;
        this.available = quantity > 0;
    }

    public boolean isAvailable() {
        return available;
    }
    //==================================================================


    // ===== BEHAVIOUR METHODS =====

    // Adds more products to stock
    public void restock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        quantity += amount;
        available = true;
    }

    // Sells products from stock
    public void sell(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        if (amount > quantity) {
            throw new IllegalArgumentException("Not enough stock");
        }

        quantity -= amount;
        available = quantity > 0;
    }

    public void applyDiscount(double percent) {
        if (percent <= 0 || percent >= 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        price = price * (1 - percent / 100);
    }

    // Returns product information as text
    @Override
    public String toString() {
        return "Product ID: " + id +
                ", Name: " + name +
                ", Price: " + price +
                ", Quantity: " + quantity +
                ", Available: " + available;
    }
}
