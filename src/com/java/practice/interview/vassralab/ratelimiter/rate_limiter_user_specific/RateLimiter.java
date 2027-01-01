package com.java.practice.interview.vassralab.ratelimiter.rate_limiter_user_specific;

import com.java.practice.interview.vassralab.ratelimiter.config.RateLimiterConfig;

public abstract class RateLimiter {

    protected final RateLimiterConfig config;

    protected RateLimiter(RateLimiterConfig config) {
        this.config = config;
    }

    public abstract boolean allowRequest(String userId);
}
