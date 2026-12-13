package app;

public class Task1 {

    static class EvenThread extends Thread {
        @Override
        public void run() {
            System.out.println("[EvenThread] старт");
            for (int i = 2; i <= 10; i += 2) {
                System.out.println("[EvenThread] " + i);
                try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
            System.out.println("[EvenThread] завершён");
        }
    }

    static class OddRunnable implements Runnable {
        @Override
        public void run() {
            System.out.println("[OddRunnable] старт");
            for (int i = 1; i <= 9; i += 2) {
                System.out.println("[OddRunnable] " + i);
                try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
            System.out.println("[OddRunnable] завершён");
        }
    }

    public static void run() throws InterruptedException {
        System.out.println("=== Задание 1: Создание потоков ===\n");

        Thread evenThread = new EvenThread();
        Thread oddThread = new Thread(new OddRunnable());

        evenThread.start();
        oddThread.start();

        evenThread.join();
        oddThread.join();

        System.out.println("\nЗадание 1 завершено.\n");
    }
}