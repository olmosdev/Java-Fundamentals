package mx.com.gm.pcworld;

public class Order {

    private final int orderId;
    private Computer[] computers;
    private static int computerCounter;
    private static final int MAX_COMPUTERS = 10;
    private int addedComputers;

    public Order() {
        this.orderId = ++Order.computerCounter;
        this.computers = new Computer[Order.MAX_COMPUTERS];
    }

    public void addComputer(Computer computer) {
        if (this.addedComputers < Order.MAX_COMPUTERS) {
            this.computers[this.addedComputers++] = computer;

        } else {
            System.out.printf("You have reached the maximum number of computers added. [Order ID: %d Limit: %d]\n", this.orderId, Order.MAX_COMPUTERS);
        }
    }
    
    public void showOrder() {
        StringBuilder output = new StringBuilder();
        output.append("Order ID #").append(this.orderId).append("\n");
        output.append("Added computers:").append("\n");
        
        for (int i = 0; i < this.addedComputers; i++) {
            output.append("\t").append(this.computers[i]).append("\n");
        }
        
        System.out.println(output);
    }
}
