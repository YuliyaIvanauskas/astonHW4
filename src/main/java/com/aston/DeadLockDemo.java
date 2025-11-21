package com.aston;

public class DeadLockDemo {
    private static final Object resource1 = new Object();
    private static final Object resource2 = new Object();

    public static void main(String[] args) {
        System.out.println("=== Демонстрация DeadLock ===");
        System.out.println("Запуск двух потоков, которые могут вызвать взаимную блокировку...");

        Thread thread1 = new Thread(() -> {
            synchronized (resource1) {
                System.out.println("Поток 1: Заблокирован resource1");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Поток 1: Ожидает resource2...");
                synchronized (resource2) {
                    System.out.println("Поток 1: Заблокирован resource2");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (resource2) {
                System.out.println("Поток 2: Заблокирован resource2");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Поток 2: Ожидает resource1...");
                synchronized (resource1) {
                    System.out.println("Поток 2: Заблокирован resource1");
                }
            }
        });

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\nЕсли вы видите это сообщение, DeadLock не произошел.");
    }
}

