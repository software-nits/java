package com.java.practice.interview.vassralab.ratelimiter.rate_limiter_entire_trafic.impl;

import com.java.practice.interview.vassralab.ratelimiter.config.RateLimiterConfig;
import com.java.practice.interview.vassralab.ratelimiter.rate_limiter_entire_trafic.TokenRateLimiter;

import java.util.concurrent.atomic.AtomicBoolean;

public class BucketTokenLimiter extends TokenRateLimiter {

    public BucketTokenLimiter(RateLimiterConfig config) {
        super(config);
    }

    @Override
    public boolean allowRequest() {
        AtomicBoolean result = new AtomicBoolean(false);
        long currentTime = getCurrentTime();
        if (tokens.get() > 0) {
            System.out.println("Available tokens: " + tokens.decrementAndGet());
            lastRefillTime = currentTime;
            result.set(true);
        } else {
            while (tokens.get() == 0) {
                try {
                    Thread.sleep(100); // Sleep for 14 seconds if tokens are exhausted
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        return result.get();
    }

    private long getCurrentTime() {
        long currentTime = System.currentTimeMillis();
        double refillRate = (double) config.getMaxTokens() /config.getWindowSizeInSeconds(); // tokens per second
        long timePassed = (currentTime - lastRefillTime) / 1000; // Convert to seconds
        int tokensToAdd = (int) (timePassed * refillRate);

        if (tokensToAdd > 0) {
            tokens.set(Math.min(tokens.get() + tokensToAdd, config.getMaxTokens()));
            lastRefillTime = currentTime;
        }
        return currentTime;
    }
}
