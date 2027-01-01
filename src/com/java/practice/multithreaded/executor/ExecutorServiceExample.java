package com.java.practice.multithreaded.executor;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ExecutorServiceExample {
    private final static int numberOfThread = 3;
    private final static long threadSleepDuration = 1000;
    private final static long timeOutDuration = 10;

    static void main() {
        factorialWithThreadPoolWithoutAutoClose();
        factorialWithThreadPoolInvokeAll();
        factorialWithThreadPoolInvokeAny();
        factorialWithThreadPool();
    }

    private static void factorialWithThreadPoolWithoutAutoClose() {
        long start = System.currentTimeMillis();
        ExecutorService executors = Executors.newFixedThreadPool(numberOfThread);

        for (int i = 1; i < 10; i++) {
            int finalI = i;
            executors.submit(() -> System.out.println(factorial(finalI)));
        }
        // After shutdown method it will not wait to complete all task in executor service without awaitTermination
        // method and start execution to next line with awaitTermination method it will wait to complete all task in
        // executor service to complete and after that it will execute next line
        executors.shutdown();
        try {
            while (executors.awaitTermination(timeOutDuration, TimeUnit.MICROSECONDS))
                System.out.println("Waiting-----------");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Total time taken: " + (System.currentTimeMillis() - start));
    }

    private static void factorialWithThreadPoolInvokeAll() {
        long start = System.currentTimeMillis();
        try (ExecutorService executors = Executors.newFixedThreadPool(numberOfThread)) {
            List<Callable<Long>> tasks = new ArrayList<>();
            for (int i = 1; i < 10; i++) {
                int finalI = i;
                tasks.add(() -> factorial(finalI));
            }
            List<Future<Long>> futures = executors.invokeAll(tasks);
            for (Future<Long> future : futures) {
                System.out.println(Thread.currentThread().getName() + " result: " + future.get());
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Total time taken: " + (System.currentTimeMillis() - start));
    }

    private static void factorialWithThreadPoolInvokeAny() {
        long start = System.currentTimeMillis();
        try (ExecutorService executors = Executors.newFixedThreadPool(numberOfThread)) {
            List<Callable<Long>> tasks = new ArrayList<>();
            List<Callable<Long>> tasksWithoutTimeOut = new ArrayList<>();
            for (int i = 1; i < 10; i++) {
                int finalI = i;
                tasks.add(() -> {
                    System.out.println("factorial for: " + finalI);
                    return factorial(finalI);
                });
                tasksWithoutTimeOut.add(() -> {
                    System.out.println("factorial for: " + finalI);
                    return factorial(finalI);
                });
            }
            // Invoke any task from list and return result
            Long resultWithoutTimeOut = executors.invokeAny(tasksWithoutTimeOut);
            System.out.println(Thread.currentThread().getName() + " resultWithoutTimeOut: " + resultWithoutTimeOut);
            // invoke tasks from list and complete any task in given time out duration or throw TimeoutException exception
            Long result = executors.invokeAny(tasks, 3000, TimeUnit.MILLISECONDS);
            System.out.println(Thread.currentThread().getName() + " result: " + result);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException | TimeoutException | CancellationException e) {
            System.out.println("Exception----");
        }
        System.out.println("Total time taken: " + (System.currentTimeMillis() - start));
    }

    private static void factorialWithThreadPool() {
        long start = System.currentTimeMillis();
        try (ExecutorService executors = Executors.newFixedThreadPool(numberOfThread)) {
            for (int i = 1; i < 10; i++) {
                int finalI = i;
                executors.submit(() -> System.out.println(factorial(finalI)));
            }
        }
        System.out.println("Total time taken: " + (System.currentTimeMillis() - start));
    }

    private static long factorial(int number) {
        try {
            Thread.sleep(threadSleepDuration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        long result = 1;
        for (int i = 1; i <= number; i++) result *= i;
        return result;
    }
}
