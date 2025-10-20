import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Order> orders = new ArrayList<>();
        orders.add(new Order(75787, 150, LocalDate.of(2025, 9, 2)));
        orders.add(new Order(25757, 200, LocalDate.of(2025, 9, 7)));
        orders.add(new Order(33666, 250, LocalDate.of(2025, 9, 9)));
        orders.add(new Order(48648, 300, LocalDate.of(2025, 9, 11)));

        LocalDate filterDate = LocalDate.of(2025, 8, 1);

        List<Order> filteredOrders = OrderFilter.filterOrdersByDate(orders, filterDate);

        System.out.println("Замовлення після " + filterDate + ":");
        for (Order order : filteredOrders) {
            System.out.println("ID клієнта: " + order.getClientId() + ", Ціна: " + order.getPrice() + ", Дата: " + order.getOrderDate());
        }
    }
}
