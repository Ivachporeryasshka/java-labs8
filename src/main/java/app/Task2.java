package app;

public class Task2 {

    private static final int TOTAL_ORDERS = 10;
    private static final int ORDERS_PER_CONSUMER = 5;
    private static final int CONSUMER_COUNT = TOTAL_ORDERS / ORDERS_PER_CONSUMER;
    private static final int QUEUE_CAPACITY = 3;

    public static void run() throws InterruptedException {
        System.out.println("=== Задание 2: Producer-Consumer (wait/notifyAll) ===\n");
        System.out.println("Заказов: " + TOTAL_ORDERS + ", потребителей: " + CONSUMER_COUNT + ", ёмкость очереди: " + QUEUE_CAPACITY);

        ShoeWarehouse warehouse = new ShoeWarehouse(QUEUE_CAPACITY);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= TOTAL_ORDERS; i++) {
                    String type = ShoeWarehouse.SHOE_TYPES.get(i % ShoeWarehouse.SHOE_TYPES.size());
                    Order order = new Order(i, type, (i % 3) + 1);
                    warehouse.receiveOrder(order);
                    Thread.sleep(30);
                }
                System.out.println("[Producer] все заказы отправлены");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Producer");

        Thread[] consumers = new Thread[CONSUMER_COUNT];
        for (int i = 0; i < CONSUMER_COUNT; i++) {
            final int consumerId = i + 1;
            consumers[i] = new Thread(() -> {
                try {
                    for (int j = 0; j < ORDERS_PER_CONSUMER; j++) {
                        warehouse.fulfillOrder();
                        Thread.sleep(50);
                    }
                    System.out.println("[Consumer-" + consumerId + "] обработал " + ORDERS_PER_CONSUMER + " заказов");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "Consumer-" + consumerId);
        }

        for (Thread c : consumers) c.start();
        producer.start();

        producer.join();
        for (Thread c : consumers) c.join();

        System.out.println("\nЗадание 2 завершено. Обработано заказов: " + TOTAL_ORDERS + "\n");
    }
}