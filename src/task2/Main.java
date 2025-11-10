package task2;

/**
 * Демонстрація роботи шаблону "Стан" на прикладі замовлення.
 */
public class Main {
    public static void main(String[] args) {
        Order order = new Order(); // Стан: NewState

        order.pay();      // → PaidState
        order.ship();     // → ShippedState
        order.deliver();  // → DeliveredState

        System.out.println("\n--- Демонстрація скасування ---");
        Order order2 = new Order(); // нове замовлення
        order2.cancel();            // скасування в NewState

        Order order3 = new Order(); // нове замовлення
        order3.pay();               // оплата
        order3.cancel();            // скасування в PaidState
    }
}
