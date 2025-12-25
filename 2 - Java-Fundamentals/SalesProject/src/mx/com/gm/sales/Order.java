package mx.com.gm.sales;

public class Order {

    private int idOrder;
    private Product products[];
    private static int orderCounter;
    private int addedProductsCounter; // Default value is 0 (In JAva)
    private static final int MAX_PRODUCTS = 10;

    // Empty Constructor
    public Order() {
        this.idOrder = ++Order.orderCounter;
        /*
        It's vitally important to define the size of the array here. 
        Remember that arrays inherit from the "Object" class. All variables that are not initialized, their default value is "null". 
        So if we do not initialize the array, it won't be possible to add elements to it.
         */
        this.products = new Product[Order.MAX_PRODUCTS]; // It's very 
    }

    public void addProduct(Product product) {
        if (this.addedProductsCounter < Order.MAX_PRODUCTS) {
            // Post increment and non-pre increment. First, we use the current value, and after it is used, its value is incremented by 1
            this.products[addedProductsCounter++] = product;
        } else {
            System.out.printf("The maximum of added products in Order ID %d has been reached: only %d were added\n", this.idOrder, Order.MAX_PRODUCTS);
        }
    }

    public double calculateTotal() {
        double total = 0;
        
        for (int index = 0; index < this.addedProductsCounter; index++) {
            // Product product = this.products[index];
            // total += product.getPrice();
            total += this.products[index].getPrice();
        }
        
        return total;
    }
    
    public void showOrder() {
        double orderTotal = this.calculateTotal();
        
        System.out.println("Order ID: " + this.idOrder);
        System.out.println("Order total: $" + orderTotal);
        System.out.println("Order products:");
        
        // Try: for + tab
        for (int i = 0; i < this.addedProductsCounter; i++) {
            System.out.println("\t" + this.products[i]);
        }
    }
}
