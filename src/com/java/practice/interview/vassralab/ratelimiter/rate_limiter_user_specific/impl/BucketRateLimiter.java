package com.java.practice.interview.vassralab.ratelimiter.rate_limiter_user_specific.impl;

import com.java.practice.interview.vassralab.ratelimiter.rate_limiter_user_specific.RateLimiter;
import com.java.practice.interview.vassralab.ratelimiter.config.RateLimiterConfig;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class BucketRateLimiter extends RateLimiter {
    // Assuming max tokens and refill every window size seconds
    Map<String, Integer> tokens = new HashMap<>();
    Map<String, Long> lastRefillTime = new HashMap<>();

    public BucketRateLimiter(RateLimiterConfig config) {
        super(config);
    }

    @Override
    public boolean allowRequest(String userId) {
        AtomicBoolean result = new AtomicBoolean(false);
        // Implementation for bucket-based rate limiting
        tokens.compute(userId, (_, _) -> {
            int availableTokens = refillTokens(userId, System.currentTimeMillis());

            if (availableTokens > 0) {
                result.set(true);
                return availableTokens - 1;
            }
            return availableTokens;
        });
        return result.get();
    }

    private int refillTokens(String userId, long currentTime) {
        Long lastRefill = lastRefillTime.computeIfAbsent(userId, _ -> currentTime);


        double refillRate = (double) config.getMaxTokens() /config.getWindowSizeInSeconds(); // tokens per second
        long timePassed = (currentTime - lastRefill) / 1000; // Convert to seconds
        int tokensToAdd = (int) (timePassed * refillRate);

        if (tokensToAdd > 0) {
            tokens.put(userId, Math.min(tokens.getOrDefault(userId, 0) + tokensToAdd, config.getMaxTokens()));
            lastRefillTime.put(userId, currentTime);
        }

        return tokens.getOrDefault(userId, 0);
    }
}
