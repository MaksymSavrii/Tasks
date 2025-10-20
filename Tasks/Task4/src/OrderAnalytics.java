public class OrderAnalytics {

    public static void main(String[] args) {
        double[] orders = {1500.5, 2350.75, 1800.0, 950.25, 3100.0, 1200.0};

        System.out.println("Максимальне замовлення: " + findMaxOrder(orders));
        System.out.println("Мінімальне замовлення: " + findMinOrder(orders));
        System.out.println("Середнє значення замовлення: " + calculateAverage(orders));

        reverseArray(orders);
        System.out.println("Масив у зворотному порядку:");
        for (double order : orders) {
            System.out.print(order + " ");
        }
    }

    public static double findMaxOrder(double[] orders) {
        double max = orders[0];
        for (double order : orders) {
            if (order > max) {
                max = order;
            }
        }
        return max;
    }

    public static double findMinOrder(double[] orders) {
        double min = orders[0];
        for (double order : orders) {
            if (order < min) {
                min = order;
            }
        }
        return min;
    }

    public static double calculateAverage(double[] orders) {
        double sum = 0;
        for (double order : orders) {
            sum += order;
        }
        return sum / orders.length;
    }

    public static void reverseArray(double[] orders) {
        int left = 0;
        int right = orders.length - 1;
        while (left < right) {
            double temp = orders[left];
            orders[left] = orders[right];
            orders[right] = temp;
            left++;
            right--;
        }
    }
}
