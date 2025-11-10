package task2;

/**
 * Стан "Скасоване замовлення".
 * Будь-які дії недоступні.
 */
public class CancelledState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Замовлення скасоване. Оплата недоступна.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Замовлення скасоване. Відправка недоступна.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Замовлення скасоване. Доставка недоступна.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Замовлення вже скасоване.");
    }
}
