import java.util.*;

public class ClientSorter {
    public static void sortClientsByOrders(List<Client> clients) {
        clients.sort(Comparator.comparingInt(Client::getNumberOfOrders).reversed());
    }
}

