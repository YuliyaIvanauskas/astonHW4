package com.aston;

public class LiveLockDemo {
    private static boolean resource1Available = true;
    private static boolean resource2Available = true;

    public static void main(String[] args) {
        System.out.println("=== Демонстрация LiveLock ===");

        Thread thread1 = new Thread(() -> {
            int attempts = 0;
            while (attempts < 10) {
                attempts++;
                if (resource1Available && resource2Available) {
                    resource1Available = false;
                    resource2Available = false;
                    System.out.println("Поток 1: Получил оба ресурса");
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                    resource1Available = true;
                    resource2Available = true;
                    System.out.println("Поток 1: Освободил ресурсы");
                } else {
                    System.out.println("Поток 1: Ресурсы заняты, уступаю...");
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            int attempts = 0;
            while (attempts < 10) {
                attempts++;
                if (resource1Available && resource2Available) {
                    resource1Available = false;
                    resource2Available = false;
                    System.out.println("Поток 2: Получил оба ресурса");
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                    resource1Available = true;
                    resource2Available = true;
                    System.out.println("Поток 2: Освободил ресурсы");
                } else {
                    System.out.println("Поток 2: Ресурсы заняты, уступаю...");
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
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

        System.out.println("\nДемонстрация LiveLock завершена.");
    }
}

