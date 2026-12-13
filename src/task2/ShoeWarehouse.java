package task2;
import java.util.LinkedList;
import java.util.Queue;

public class ShoeWarehouse {
    public static final String[] SHOE_TYPES = {"Nike", "Adidas", "Puma", "Demix"};
    private final Queue<Order> orders = new LinkedList<>();
    private final int capacity;

    public ShoeWarehouse(int capacity) { this.capacity = capacity; }

    public synchronized void receiveOrder(Order order) throws InterruptedException {
        while (orders.size() >= capacity) wait();
        orders.add(order);
        System.out.println("Получен: " + order + " | в очереди: " + orders.size());
        notifyAll();
    }

    public synchronized Order fulfillOrder() throws InterruptedException {
        while (orders.isEmpty()) wait();
        Order order = orders.poll();
        System.out.println("Выдан:  " + order + " | в очереди: " + orders.size());
        notifyAll();
        return order;
    }
}