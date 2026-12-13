package app;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ShoeWarehouse {

    public static final List<String> SHOE_TYPES = List.of("Nike", "Adidas", "Puma", "Reebok", "New Balance");

    private final Queue<Order> queue = new LinkedList<>();
    private final int capacity;
    private boolean done = false;

    public ShoeWarehouse(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void receiveOrder(Order order) throws InterruptedException {
        while (queue.size() >= capacity) {
            System.out.println(Thread.currentThread().getName() + ": склад полон, ждём...");
            wait();
        }
        queue.add(order);
        System.out.println(Thread.currentThread().getName() + ": принят заказ " + order);
        notifyAll();
    }

    public synchronized Order fulfillOrder() throws InterruptedException {
        while (queue.isEmpty()) {
            System.out.println(Thread.currentThread().getName() + ": склад пуст, ждём...");
            wait();
        }
        Order order = queue.poll();
        System.out.println(Thread.currentThread().getName() + ": обработан заказ " + order);
        notifyAll();
        return order;
    }

    public synchronized void receiveOrderAsync(Order order) throws InterruptedException {
        while (queue.size() >= capacity) {
            wait();
        }
        queue.add(order);
        System.out.println(Thread.currentThread().getName() + ": принят заказ " + order);
        notifyAll();
    }

    public synchronized void markDone() {
        done = true;
        notifyAll();
    }

    public synchronized boolean isDone() {
        return done;
    }

    public synchronized int queueSize() {
        return queue.size();
    }
}