package task2;

/**
 * Стан "Нове замовлення".
 * Можна оплатити або скасувати.
 */
public class NewState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Замовлення оплачено.");
        order.setState(new PaidState());
    }

    @Override
    public void ship(Order order) {
        System.out.println("Неможливо відправити нове замовлення без оплати.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Неможливо доставити замовлення без оплати та відправки.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Замовлення скасовано.");
        order.setState(new CancelledState());
    }
}
