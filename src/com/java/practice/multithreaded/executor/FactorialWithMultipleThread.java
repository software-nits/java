package com.java.practice.multithreaded.executor;

public class FactorialWithMultipleThread {
    static void main() {
        long start = System.currentTimeMillis();

        // Here we need to create multiple thread manually and after completing it's not reusable
        Thread[] threads = new Thread[10];
        for (int i = 1; i <= 10; i++) {
            int finalI = i;
            threads[finalI - 1] = new Thread(() -> {
                long result = factorial(finalI);
                System.out.println(result);
            });
            threads[finalI - 1].start();
        }
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Total time taken: " + (System.currentTimeMillis() - start));
    }

    private static long factorial(int number) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        long result = 1;
        for (int i = 1; i <= number; i++) result *= i;
        return result;
    }
}
