import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Client> clients = new ArrayList<>();
        clients.add(new Client("Person1", 5));
        clients.add(new Client("Person2", 3));
        clients.add(new Client("Person3", 10));
        clients.add(new Client("Person4", 7));

        System.out.println("Перед сортуванням:");
        clients.forEach(System.out::println);

        ClientSorter.sortClientsByOrders(clients);

        System.out.println("\nПісля сортування:");
        clients.forEach(System.out::println);
    }
}

