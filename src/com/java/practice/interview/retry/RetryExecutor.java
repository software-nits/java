package com.java.practice.interview.retry;


import java.util.concurrent.TimeoutException;
import java.util.function.Supplier;

public class RetryExecutor {

    private final ExponentialBackoffStrategy retryStrategy;

    public RetryExecutor(ExponentialBackoffStrategy retryStrategy) {
        this.retryStrategy = new ExponentialBackoffStrategy(3, 1000);
    }

    public <T> T execute(Supplier<T> operation) {
        int attempt = 1;
        while (true) {
            try {
                System.out.println("Executing attempt: " + attempt);
                if (attempt < 3) {
                    throw new TimeoutException("Simulated failure");
                }
                return operation.get();
            } catch (Exception ex) {
                if (!retryStrategy.shouldRetry(attempt, ex)) {
                    throw new RuntimeException("All retry attempts failed", ex);
                }
                long delay = retryStrategy.getDelay(attempt);
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Retry interrupted", ie);
                }
                attempt++;
            }
        }
    }
}

