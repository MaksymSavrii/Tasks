import java.time.LocalDate;

public class Order {
    private int clientId;
    private double price;
    private LocalDate orderDate;

    public Order(int clientId, double price, LocalDate orderDate) {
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

    public LocalDate getOrderDate() {
        return orderDate;
    }
}

