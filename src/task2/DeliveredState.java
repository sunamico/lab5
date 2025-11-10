package task2;

/**
 * Стан "Доставлене замовлення".
 * Усі дії більше недоступні.
 */
public class DeliveredState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Замовлення вже доставлено. Дія недоступна.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Замовлення вже доставлено. Дія недоступна.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Замовлення вже доставлено.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Неможливо скасувати доставлене замовлення.");
    }
}
