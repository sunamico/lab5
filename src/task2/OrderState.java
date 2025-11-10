package task2;

/**
 * Абстрактний стан замовлення.
 * Визначає дії, які можна виконати із замовленням.
 */
public interface OrderState {
    void pay(Order order);
    void ship(Order order);
    void deliver(Order order);
    void cancel(Order order);
}
