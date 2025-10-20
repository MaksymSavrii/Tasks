public class Main {
    public static void main(String[] args) {
        DataContainer<Order> orderContainer = new DataContainer<>();
        orderContainer.add(new Order(841, 1500));
        orderContainer.add(new Order(247, 2300));
        orderContainer.add(new Order(473, 1800));

        System.out.println("Orders:");
        orderContainer.printAll();
        System.out.println("Order at index 1:");
        System.out.println(orderContainer.get(1));
        orderContainer.remove(new Order(2, 0));

        DataContainer<Client> clientContainer = new DataContainer<>();
        clientContainer.add(new Client(34754, "Person1"));
        clientContainer.add(new Client(10642, "Person2"));
        clientContainer.add(new Client(15903, "Person3"));

        System.out.println("\nClients:");
        clientContainer.printAll();
        System.out.println("Client at index 0:");
        System.out.println(clientContainer.get(0));
    }
}
