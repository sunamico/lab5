package task2;

/**
 * Стан "Відправлене замовлення".
 * Можна лише доставити.
 */
public class ShippedState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Замовлення вже оплачено.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Замовлення вже відправлене.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Замовлення доставлено клієнту.");
        order.setState(new DeliveredState());
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Неможливо скасувати замовлення, яке вже відправлено.");
    }
}
