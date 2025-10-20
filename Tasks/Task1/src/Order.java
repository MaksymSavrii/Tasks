import java.util.Date;

public class Order {
    private int clientId;
    private double price;
    private Date orderDate;

    public Order(int clientId, double price, Date orderDate) {
        this.clientId = clientId;
        this.price = price;
        this.orderDate = orderDate;
    }

    public int getClientId() {
        return clientId;
    }

    public double getPrice() {
        return price;
    }

    public Date getOrderDate() {
        return orderDate;
    }
}
