package task2;

/**
 * Клас-контекст, який містить поточний стан замовлення.
 * Усі дії делегуються поточному стану.
 */
public class Order {
    private OrderState state;

    public Order() {
        state = new NewState(); // Початковий стан
        System.out.println("Створено нове замовлення.");
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void pay() {
        state.pay(this);
    }

    public void ship() {
        state.ship(this);
    }

    public void deliver() {
        state.deliver(this);
    }

    public void cancel() {
        state.cancel(this);
    }
}
