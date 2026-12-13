package app;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Task3 {

    private static final int TOTAL_ORDERS = 10;
    private static final int ORDERS_PER_CONSUMER = 5;
    private static final int CONSUMER_COUNT = TOTAL_ORDERS / ORDERS_PER_CONSUMER;
    private static final int QUEUE_CAPACITY = 3;

    public static void run() throws InterruptedException, ExecutionException {
        System.out.println("=== Задание 3: ExecutorService ===\n");
        System.out.println("Заказов: " + TOTAL_ORDERS + ", потребителей: " + CONSUMER_COUNT + ", ёмкость очереди: " + QUEUE_CAPACITY);

        ShoeWarehouse warehouse = new ShoeWarehouse(QUEUE_CAPACITY);

        ExecutorService producerPool = Executors.newSingleThreadExecutor();
        ExecutorService consumerPool = Executors.newFixedThreadPool(CONSUMER_COUNT);

        List<Future<?>> consumerFutures = new ArrayList<>();
        for (int i = 0; i < CONSUMER_COUNT; i++) {
            final int consumerId = i + 1;
            Future<?> f = consumerPool.submit(() -> {
                try {
                    for (int j = 0; j < ORDERS_PER_CONSUMER; j++) {
                        Order order = warehouse.fulfillOrder();
                        Thread.sleep(50);
                    }
                    System.out.println("[Consumer-" + consumerId + "] обработал " + ORDERS_PER_CONSUMER + " заказов");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            consumerFutures.add(f);
        }

        Future<?> producerFuture = producerPool.submit(() -> {
            try {
                for (int i = 1; i <= TOTAL_ORDERS; i++) {
                    String type = ShoeWarehouse.SHOE_TYPES.get(i % ShoeWarehouse.SHOE_TYPES.size());
                    Order order = new Order(i, type, (i % 3) + 1);
                    warehouse.receiveOrderAsync(order);
                    Thread.sleep(30);
                }
                System.out.println("[ProducerPool] все заказы отправлены");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producerFuture.get();
        producerPool.shutdown();
        producerPool.awaitTermination(10, TimeUnit.SECONDS);

        Thread.sleep(500);
        warehouse.markDone();

        consumerPool.shutdown();
        if (!consumerPool.awaitTermination(10, TimeUnit.SECONDS)) {
            consumerPool.shutdownNow();
        }

        for (Future<?> f : consumerFutures) {
            try { f.get(5, TimeUnit.SECONDS); } catch (Exception ignored) {}
        }

        System.out.println("\nЗадание 3 завершено. Обработано заказов: " + TOTAL_ORDERS + "\n");
    }
}