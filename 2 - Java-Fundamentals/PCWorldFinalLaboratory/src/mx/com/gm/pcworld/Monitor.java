package mx.com.gm.pcworld;

public class Monitor {

    private final int monitorId;
    private String brand;
    private double monitorSize;
    private static int monitorCounter;

    private Monitor() {
        this.monitorId = ++Monitor.monitorCounter;
    }

    public Monitor(String brand, double monitorSize) {
        this();
        this.brand = brand;
        this.monitorSize = monitorSize;
    }

    public int getMonitorId() {
        return this.monitorId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getMonitorSize() {
        return monitorSize;
    }

    public void setMonitorSize(double monitorSize) {
        this.monitorSize = monitorSize;
    }

    @Override
    public String toString() {
        return "Monitor{" + "monitorId=" + monitorId + ", brand=" + brand + ", monitorSize=" + monitorSize + '}';
    }

}
