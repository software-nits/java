package com.java.practice.interview.vassralab.ratelimiter.rate_limiter_user_specific.impl;

import com.java.practice.interview.vassralab.ratelimiter.rate_limiter_user_specific.RateLimiter;
import com.java.practice.interview.vassralab.ratelimiter.config.RateLimiterConfig;

public class SlidingWindowRateLimiter extends RateLimiter {

    public SlidingWindowRateLimiter(RateLimiterConfig config) {
        super(config);
    }

    @Override
    public boolean allowRequest(String userId) {
        // Implement the sliding window rate limiting logic here
        return true; // Placeholder implementation
    }
}
