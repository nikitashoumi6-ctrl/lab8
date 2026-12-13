package task3;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int n = 15, consumersCount = 3, ordersPerConsumer = 5;
        ShoeWarehouse warehouse = new ShoeWarehouse(5, consumersCount);

        for (int i = 0; i < consumersCount; i++) warehouse.startConsumers(ordersPerConsumer);

        ExecutorService producerPool = Executors.newFixedThreadPool(2); // пул в main для отправки
        for (int i = 1; i <= n; i++) {
            final int id = i;
            producerPool.submit(() -> {
                try {
                    warehouse.receiveOrder(new Order(id, ShoeWarehouse.SHOE_TYPES[id % 4], 10));
                    Thread.sleep(50);
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            });
        }

        producerPool.shutdown();
        producerPool.awaitTermination(10, TimeUnit.SECONDS);
        warehouse.shutdown();
        warehouse.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("Все заказы обработаны");
    }
}