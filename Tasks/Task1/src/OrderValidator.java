import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OrderValidator {

    public static void validateOrders(List<Order> orders) {
        Set<Integer> clientIds = new HashSet<>();

        for (Order order : orders) {

            if (order.getPrice() < 0) {
                System.out.println("Помилка: Ціна замовлення не може бути від'ємною.");
                return;
            }


            if (!clientIds.add(order.getClientId())) {
                System.out.println("Помилка: Ідентифікатор клієнта " + order.getClientId() + " повторюється.");
                return;
            }


            if (order.getOrderDate() == null) {
                System.out.println("Помилка: Дата замовлення не може бути порожньою.");
                return;
            }
        }

        System.out.println("Усі замовлення перевірено успішно.");
    }
}
