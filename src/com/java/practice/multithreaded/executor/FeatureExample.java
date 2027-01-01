package com.java.practice.multithreaded.executor;

import java.util.concurrent.*;

public class FeatureExample {
    static void main() {
        withRunnable();
        runnableWithReturn();
        withCallable();
    }

    private static void withRunnable() {
        try (ExecutorService executorService = Executors.newSingleThreadExecutor()) {
            Runnable runnable = () -> System.out.println(Thread.currentThread().getName());
            Future<?> submit = executorService.submit(runnable);
            // Here submit.get() will return null as it is using runnable object
            System.out.println("feature returned value with runnable task is: " + submit.get());

            if (submit.isDone()) System.out.println("Task completed");
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("end of main method");
    }

    private static void runnableWithReturn() {
        try (ExecutorService executorService = Executors.newSingleThreadExecutor()) {
            Runnable runnableWithReturn = () -> System.out.println(Thread.currentThread().getName());
            Future<String> submit = executorService.submit(runnableWithReturn, "Success");
            // Here submit.get() will return success as submit method is using runnable object with success return value
            System.out.println("feature returned value with runnable task is: " + submit.get());
            if (submit.isDone()) System.out.println("Task completed");
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("end of main method");
    }

    private static void withCallable() {
        try (ExecutorService executorService = Executors.newSingleThreadExecutor()) {
            Callable<Integer> callable = () -> {
                System.out.println(Thread.currentThread().getName());
                return 3;
            };
            Future<Integer> submit = executorService.submit(callable);

            System.out.println("feature returned value with callable task is: " + submit.get());
            // After calling get method only isDone return true otherwise task will not complete and return false
            if (submit.isDone()) System.out.println("Task completed");
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("end of main method");
    }
}
