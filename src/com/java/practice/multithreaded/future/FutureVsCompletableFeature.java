package com.java.practice.multithreaded.future;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FutureVsCompletableFeature {
    private final static long twoSecondThreadSleepDuration = 2000;
    private final static boolean error = true;
    static void main() {
        Map<String, Integer> map = new ConcurrentHashMap<>();
        blockingFuture();
        nonBlockingCompletableFuture();
        manualCompletionCompletableFuture();
        callbackChaining();
        combiningMultipleFutures();
        exceptionHandling();
    }

    private static void blockingFuture() {
        System.out.println("started blockingFuture method");
        long start = System.currentTimeMillis();
        try(ExecutorService executor = Executors.newSingleThreadExecutor()) {
            Future<String> future = executor.submit(() -> {
                Thread.sleep(twoSecondThreadSleepDuration);
                return "Result";
            });

            // Must block to get result
            String result = future.get(); // Blocks for 2 seconds
            System.out.println(result);
        } catch (ExecutionException | InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("completed blockingFuture method");
        System.out.println("Total time taken: " + (System.currentTimeMillis() - start));
    }
    private static void nonBlockingCompletableFuture() {
        System.out.println("started nonBlockingCompletableFuture method");
        long start = System.currentTimeMillis();
        // Runs when result is ready, no blocking
        CompletableFuture<Void> voidCompletableFuture = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2*twoSecondThreadSleepDuration);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Result";
        }).thenAccept(System.out::println);

        try {
            voidCompletableFuture.get();
        } catch (InterruptedException | ExecutionException e) {
            Thread.currentThread().interrupt();
        }
        // Continue with other work while async task runs
        System.out.println("Doing other work...");
        System.out.println("completed nonBlockingCompletableFuture method");
        System.out.println("Total time taken: " + (System.currentTimeMillis() - start));
    }
    private static void manualCompletionCompletableFuture() {
        System.out.println("started manualCompletionCompletableFuture method");
        long start = System.currentTimeMillis();
        CompletableFuture<String> future = new CompletableFuture<>();

        // Complete from another thread
        new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            future.complete("Manual result");
        }).start();

        // Or complete exceptionally
        if (error) {
            future.completeExceptionally(new RuntimeException("Failed"));
        }

        try {
            String result = future.get(); // Gets "Manual result"
            System.out.println(result);
        } catch (InterruptedException | ExecutionException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("completed manualCompletionCompletableFuture method");
        System.out.println("Total time taken: " + (System.currentTimeMillis() - start));
    }
    private static void callbackChaining() {
        System.out.println("started callbackChaining method");
        long startMain = System.currentTimeMillis();
        long start = System.currentTimeMillis();
        // Painful nesting
        try {
            Future<Order> orderFuture = getOrderAsync();
            Order order = orderFuture.get();
            Future<Payment> paymentFuture = processPaymentAsync(order);
            Payment payment = paymentFuture.get();
            Future<Receipt> receiptFuture = generateReceiptAsync(payment);
            System.out.println(receiptFuture.get().receiptId());
        } catch (InterruptedException | ExecutionException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("completed feature nesting....");
        System.out.println("Total time taken for feature nesting: " + (System.currentTimeMillis() - start));
        start = System.currentTimeMillis();
        System.out.println("started completable future chaining with sync");
        // then apply sync
        CompletableFuture<Void> receiptCompletableFuture = CompletableFuture
                .supplyAsync(FutureVsCompletableFeature::getOrder)
                .thenApply(FutureVsCompletableFeature::processPayment)
                .thenApply(FutureVsCompletableFeature::generateReceipt)
                .thenAccept(receipt-> System.out.println("with apply sync "+receipt.receiptId()));
        System.out.println("Total time taken for completable future chaining with sync: " + (System.currentTimeMillis() - start));
        System.out.println("completed completable future chaining with sync");
        Predicate<Integer> check = num -> num>10;
        Function<String, Integer> function = Integer::parseInt;
        Consumer<String> consumer = System.out::println;
        Supplier<String> supplier = () -> "Hello";

        start = System.currentTimeMillis();
        System.out.println("started completable future chaining with async");
        // then apply async
        CompletableFuture<Void> voidCompletableFuture = CompletableFuture
                .supplyAsync(FutureVsCompletableFeature::getOrder)
                .thenApplyAsync(FutureVsCompletableFeature::processPayment)
                .thenApplyAsync(FutureVsCompletableFeature::generateReceipt)
                .thenAcceptAsync(receipt -> System.out.println("with apply async "+receipt.receiptId()));

        System.out.println("Total time taken for completable future chaining with async: " + (System.currentTimeMillis() - start));
        System.out.println("completed completable future chaining with async");

        System.out.println("join and get from completable feature "+receiptCompletableFuture.join());
        System.out.println("join and get from completable feature "+voidCompletableFuture.join());
        System.out.println("Total time taken for completing callbackChaining method: " + (System.currentTimeMillis() - startMain));
        System.out.println("completed callbackChaining method");
    }
    private static void combiningMultipleFutures() {
        System.out.println("started combiningMultipleFutures method");
        long start = System.currentTimeMillis();
        // Painful nesting
        Future<Order> orderFuture = getOrderAsync();
        Future<Payment> paymentFuture = getPaymentAsync();
        try {
            // Must wait for both sequentially or use complex CountDownLatch
            Order order = orderFuture.get();
            Payment payment = paymentFuture.get();
            System.out.println(order.orderId()+":"+payment.paymentId());
        } catch (InterruptedException | ExecutionException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("completed feature combining....");
        System.out.println("Total time taken for feature combining: " + (System.currentTimeMillis() - start));
        start = System.currentTimeMillis();
        System.out.println("started completable future combining");
        // then apply sync
        CompletableFuture<Order> orderCompletableFuture = CompletableFuture.supplyAsync(FutureVsCompletableFeature::getOrder);
        CompletableFuture<Payment> paymentCompletableFuture = CompletableFuture.supplyAsync(()->new Payment(UUID.randomUUID().toString()));

        // Combine results when both complete
        CompletableFuture<Receipt> receiptCompletableFuture = orderCompletableFuture
                .thenCombine(paymentCompletableFuture, (order, payment) -> new Receipt(order.orderId()+" : "+payment.paymentId()));

        // Run multiple tasks and wait for all
//        CompletableFuture.allOf(task1, task2, task3).join();

        // Race condition - get first completed
//        CompletableFuture.anyOf(api1, api2, api3).thenAccept(firstResult -> ...);
        System.out.println("join and get from completable feature "+receiptCompletableFuture.join());
        System.out.println("completed completable future chaining");
        System.out.println("Total time taken for completable feature nesting: " + (System.currentTimeMillis() - start));
        System.out.println("completed combiningMultipleFutures method");
    }
    private static void exceptionHandling() {
        System.out.println("started exceptionHandling method");
        long start = System.currentTimeMillis();
        try(ExecutorService executor = Executors.newSingleThreadExecutor()) {
            Future<String> future = executor.submit(() -> {
                throw new RuntimeException("Error");
            });

            try {
                String result = future.get();
                System.out.println("trying to get result after exception..."+result);
            } catch (ExecutionException e) {
                // Wrapped exception
                Throwable cause = e.getCause();
                System.out.println("exception occurred while trying to get result after exception..."+cause.getMessage());
            }
            // No way to provide fallback value or recovery logic
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }


        System.out.println("completed feature exception handling....");
        System.out.println("Total time taken for feature exception handling: " + (System.currentTimeMillis() - start));
        start = System.currentTimeMillis();
        System.out.println("started completable future exception handling");
        // then apply sync
        CompletableFuture<String> failed = CompletableFuture.supplyAsync(() -> {
                    if (error) throw new RuntimeException("Failed");
                    return "Success";
                })
                .exceptionally(ex -> {
                    System.err.println("Error: " + ex.getMessage());
                    return "Default Value"; // Fallback
                })
//                .thenAccept(System.out::println)

                // Or handle both success and failure
                .handle((result, ex) -> {
                    if (ex != null) return "Fallback";
                    return result;
                });
        System.out.println("exception return value "+failed.join());
        System.out.println("completed completable future exception handling");
        System.out.println("Total time taken for completable feature exception handling: " + (System.currentTimeMillis() - start));
        System.out.println("completed combiningMultipleFutures method");
    }

    private static Future<Payment> getPaymentAsync() {
        Future<Payment> future = null;
        try(ExecutorService executor = Executors.newSingleThreadExecutor()) {
            future = executor.submit(() -> {
                Thread.sleep(twoSecondThreadSleepDuration);
                return new Payment(UUID.randomUUID().toString());
            });

            // Must block to get result
            Payment payment = future.get(); // Blocks for 2 seconds
            System.out.println(payment.paymentId());
        } catch (ExecutionException | InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return future;
    }

    private static Order getOrder() {
        try {
            Thread.sleep(twoSecondThreadSleepDuration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return new Order(UUID.randomUUID().toString());
    }

    private static Receipt generateReceipt(Payment payment) {
        try {
            Thread.sleep(twoSecondThreadSleepDuration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return new Receipt("c_recipt_id_"+payment.paymentId());
    }

    private static Payment processPayment(Order order) {
        try {
            Thread.sleep(twoSecondThreadSleepDuration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return new Payment("c_payment_id_"+order.orderId());
    }

    private static Future<Receipt> generateReceiptAsync(Payment payment) {
        Future<Receipt> future = null;
        try(ExecutorService executor = Executors.newSingleThreadExecutor()) {
            future = executor.submit(() -> {
                Thread.sleep(twoSecondThreadSleepDuration);
                return new Receipt("f_receipt_id_" + payment.paymentId());
            });

            // Must block to get result
            Receipt receipt = future.get(); // Blocks for 2 seconds
            System.out.println(receipt.receiptId());
        } catch (ExecutionException | InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return future;
    }

    private static Future<Payment> processPaymentAsync(Order order) {
        Future<Payment> future = null;
        try(ExecutorService executor = Executors.newSingleThreadExecutor()) {
            future = executor.submit(() -> {
                Thread.sleep(twoSecondThreadSleepDuration);
                return new Payment("f_payment_id_" + order.orderId());
            });

            // Must block to get result
            Payment payment = future.get(); // Blocks for 2 seconds
            System.out.println(payment.paymentId());
        } catch (ExecutionException | InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return future;
    }

    private static Future<Order> getOrderAsync() {
        Future<Order> future = null;
        try(ExecutorService executor = Executors.newSingleThreadExecutor()) {
            future = executor.submit(() -> {
                Thread.sleep(twoSecondThreadSleepDuration);
                return new Order(UUID.randomUUID().toString());
            });

            // Must block to get result
            Order order = future.get(); // Blocks for 2 seconds
            System.out.println(order.orderId());
        } catch (ExecutionException | InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return future;
    }

    record Order(String orderId) { }

    record Payment(String paymentId) { }

    record Receipt(String receiptId) { }
}
