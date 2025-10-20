public class Client {
    private String name;
    private int numberOfOrders;

    public Client(String name, int numberOfOrders) {
        this.name = name;
        this.numberOfOrders = numberOfOrders;
    }

    public String getName() {
        return name;
    }

    public int getNumberOfOrders() {
        return numberOfOrders;
    }

    @Override
    public String toString() {
        return "Client{name='" + name + "', numberOfOrders=" + numberOfOrders + '}';
    }
}


