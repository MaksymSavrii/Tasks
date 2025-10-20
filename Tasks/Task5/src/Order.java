public class Order {
    private int id;
    private double price;

    public Order(int id, double price) {
        this.id = id;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Order{id=" + id + ", price=" + price + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Order order = (Order) obj;
        return id == order.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}

