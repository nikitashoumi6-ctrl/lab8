package task3;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ShoeWarehouse {
    public static final String[] SHOE_TYPES = {"Nike", "Adidas", "Puma", "Demix"};
    private final Queue<Order> orders = new LinkedList<>();
    private final int capacity;
    private final ExecutorService consumerPool;

    public ShoeWarehouse(int capacity, int consumerThreads) {
        this.capacity = capacity;
        this.consumerPool = Executors.newFixedThreadPool(consumerThreads);
    }

    public synchronized void receiveOrder(Order order) throws InterruptedException {
        while (orders.size() >= capacity) wait();
        orders.add(order);
        System.out.println("Получен: " + order + " | в очереди: " + orders.size());
        notifyAll();
    }

    private synchronized void fulfillOrder() throws InterruptedException {
        while (orders.isEmpty()) wait();
        Order order = orders.poll();
        System.out.println("Выдан:  " + order + " | в очереди: " + orders.size());
        notifyAll();
    }

    public void startConsumers(int ordersPerConsumer) {
        consumerPool.submit(() -> {
            for (int j = 0; j < ordersPerConsumer; j++) {
                try { fulfillOrder(); Thread.sleep(100); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        });
    }

    public void shutdown() { consumerPool.shutdown(); }
    public boolean awaitTermination(long t, TimeUnit u) throws InterruptedException {
        return consumerPool.awaitTermination(t, u);
    }
}