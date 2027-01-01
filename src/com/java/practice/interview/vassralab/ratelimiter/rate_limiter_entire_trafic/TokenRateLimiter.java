package com.java.practice.interview.vassralab.ratelimiter.rate_limiter_entire_trafic;

import com.java.practice.interview.vassralab.ratelimiter.config.RateLimiterConfig;

import java.util.concurrent.atomic.AtomicInteger;

public abstract class TokenRateLimiter {
    public RateLimiterConfig config;
    public AtomicInteger tokens;
    public long lastRefillTime;
    public TokenRateLimiter(RateLimiterConfig config) {
        this.config = config;
        this.tokens = new AtomicInteger(config.getMaxTokens());
        this.lastRefillTime = System.currentTimeMillis();
    }

    public abstract boolean allowRequest();
}
