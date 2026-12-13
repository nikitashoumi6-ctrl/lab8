package task2;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        int n = 15, consumersCount = 3;
        ShoeWarehouse warehouse = new ShoeWarehouse(5);

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= n; i++) {
                try {
                    warehouse.receiveOrder(new Order(i, ShoeWarehouse.SHOE_TYPES[i % 4], 10));
                    Thread.sleep(50);
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        });

        Thread[] consumers = new Thread[consumersCount];
        for (int i = 0; i < consumersCount; i++) {
            consumers[i] = new Thread(() -> {
                for (int j = 0; j < 5; j++) {
                    try { warehouse.fulfillOrder(); Thread.sleep(100); }
                    catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                }
            });
        }

        for (Thread c : consumers) c.start();
        producer.start();
        producer.join();
        for (Thread c : consumers) c.join();
        System.out.println("Все заказы обработаны");
    }
}