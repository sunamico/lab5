package task2;

/**
 * Стан "Оплачене замовлення".
 * Можна відправити або скасувати.
 */
public class PaidState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Замовлення вже оплачено.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Замовлення відправлено.");
        order.setState(new ShippedState());
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Неможливо доставити замовлення, яке ще не відправлено.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Оплачене замовлення скасовано. Гроші повернуто.");
        order.setState(new CancelledState());
    }
}
