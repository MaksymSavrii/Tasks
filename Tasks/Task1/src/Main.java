import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Order> orders = new ArrayList<>();
        orders.add(new Order(18357, 150.0, new Date()));
        orders.add(new Order(26578, 50.0, new Date()));
        orders.add(new Order(34543, 200.0, new Date()));
        orders.add(new Order(67834, 300.0, new Date()));

        OrderValidator.validateOrders(orders);
    }
}


