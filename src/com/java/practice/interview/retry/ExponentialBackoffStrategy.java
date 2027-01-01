package com.java.practice.interview.retry;


import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class ExponentialBackoffStrategy {

    private final int maxAttempts;
    private final long initialDelay;

    public ExponentialBackoffStrategy(int maxAttempts, long initialDelay) {
        this.maxAttempts = maxAttempts;
        this.initialDelay = initialDelay;
    }

    public boolean shouldRetry(int attempt, Exception exception) {

        System.out.printf("Attempt #%d: %s\n", attempt, exception.getMessage());
        return attempt < maxAttempts && (exception instanceof IOException || exception instanceof TimeoutException);
    }

    public long getDelay(int attempt) {
        return initialDelay * (long) Math.pow(2, attempt - 1);
    }
}

