package app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String help = """
                =====================================
                Лабораторная №9: Многопоточность
                1 - создание потоков (чётные/нечётные)
                2 - Producer-Consumer (wait/notifyAll)
                3 - ExecutorService
                0 - выход
                =====================================
                """;
        System.out.println(help);
        int choice = 0;
        do {
            System.out.print("Номер (0-3): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Не число!");
                scanner.next();
                continue;
            }
            choice = scanner.nextInt();
            switch (choice) {
                case 1 -> Task1.run();
                case 2 -> Task2.run();
                case 3 -> Task3.run();
                case 0 -> System.out.println("Выход");
                default -> System.out.println("Нет такого");
            }
            System.out.println();
        } while (choice != 0);
        scanner.close();
    }
}