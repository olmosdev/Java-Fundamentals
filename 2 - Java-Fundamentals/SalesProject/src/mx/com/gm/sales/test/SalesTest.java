package mx.com.gm.sales.test;

import mx.com.gm.sales.*;

public class SalesTest {

    public static void main(String[] args) {
        // Products 
        Product[] products1 = createProductList(7);
        Product[] products2 = createProductList(11);
        
        // Orders
        Order order1 = new Order();
        Order order2 = new Order();
        
        // Filling Orders
        fillOrder(order1, products1);
        fillOrder(order2, products2);
        
        // Showing Orders
        order1.showOrder();
        order2.showOrder();
    }
    
    // Static functions can only call other static functions "static context"
    public static Product[] createProductList(int requiredProducts) {
        String[] nameProducts = {
            "Producto A", "Producto B", "Producto C", "Producto D", "Producto E", "Producto F", 
            "Producto G", "Producto H","Producto I","Producto J", "Producto K"
        };
        double[] priceProducts = {12.90, 38, 40, 10.55, 100.40, 210, 35, 90, 66.10, 78, 200};
        Product[] products = new Product[requiredProducts];
        
        for (int i = 0; i < requiredProducts; i++) {
            products[i] = new Product(nameProducts[i], priceProducts[i]);
        }
        
        return products;
    }
    
    public static void fillOrder(Order order, Product[] productList) {
        // Adding products to an order
        /*for (int i = 0; i < productList.length; i++) {
        order.addProduct(productList[i]);
        }*/
        for (Product product : productList) {
            order.addProduct(product);
        }
    }
}
