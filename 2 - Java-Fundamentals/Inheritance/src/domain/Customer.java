package domain;

// https://www.discoduroderoer.es/clase-date-de-java/
import java.util.Date;

public class Customer extends Person {
    private int customerId;
    private Date registrationDate;
    private boolean vip; // Very important person
    private static int customerCounter;
    
    public Customer(Date registrationDate, boolean vip, String name, char gender, int age, String address) {
        super(name, gender, age, address);
        this.customerId = ++Customer.customerCounter;
        this.registrationDate = registrationDate;
        this.vip = vip;
    }

    public int getCustomerId() {
        return customerId;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Date registrationDate) {
        this.registrationDate = registrationDate;
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Customer{");
        sb.append("\n\t");
        sb.append("customerId=").append(customerId);
        sb.append(", registrationDate=").append(registrationDate);
        sb.append(", vip=").append(vip);
        sb.append(",\n\t");
        sb.append(super.toString());
        sb.append("\n");
        sb.append('}');
        return sb.toString();
    }
    
}
