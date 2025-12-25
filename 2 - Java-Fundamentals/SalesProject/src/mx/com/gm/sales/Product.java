package mx.com.gm.sales;

public class Product {

    private final int idProduct;
    private String name;
    private double price;
    private static int productCounter;

    private Product() {
        this.idProduct = ++Product.productCounter;
    }

    public Product(String name, double price) {
        // Calling the private empty constructor. To verify this, try ctrl click on the call
        this();
        this.name = name;
        this.price = price;
    }

    public int getIdProduct() {
        return idProduct;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" + "idProduct=" + idProduct + ", name=" + name + ", price=" + price + '}';
    }

}
