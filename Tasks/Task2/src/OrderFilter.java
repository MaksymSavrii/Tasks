import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class OrderFilter {


    public static List<Order> filterOrdersByDate(List<Order> orders, LocalDate date) {
        return orders.stream()
                .filter(order -> order.getOrderDate().isAfter(date))
                .collect(Collectors.toList());
    }
}

