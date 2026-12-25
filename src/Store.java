public class Store {

    private Product[] products;

    public Store(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        products = new Product[capacity];
    }

    //Add a product to the Store
    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        for (int i = 0; i < products.length; i++) {

            if (products[i] == null) {
                products[i] = product;
                return;
            }
        }

        throw new IllegalStateException("Store is full");
    }

    //Remove a product
    public boolean removeProduct(int id) {
        for (int i = 0; i < products.length; i++) {

            if (products[i] != null && products[i].getId() == id) {
                products[i] = null;
                return true;
            }
        }

        return false;
    }

    public Product findProductById(int id) {

        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].getId() == id) {
                return products[i];
            }
        }

        return null;
    }

    public int getTotalProducts() {
        int count = 0;

        for (int i = 0; i < products.length; i++) {
            if (products[i] != null) {
                count++;
            }
        }
        return count;
    }

    public int getAvailableProducts() {
        int count = 0;

        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].isAvailable()) {
                count++;
            }
        }
        return count;
    }

    public double getAveragePrice() {
        double sum = 0;
        int count = 0;
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null) {
                sum += products[i].getPrice();
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }
}


