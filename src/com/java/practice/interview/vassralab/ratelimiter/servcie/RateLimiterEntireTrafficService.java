package com.java.practice.interview.vassralab.ratelimiter.servcie;

import com.java.practice.interview.vassralab.ratelimiter.config.RateLimiterConfig;
import com.java.practice.interview.vassralab.ratelimiter.constants.RateLimiterAlgo;
import com.java.practice.interview.vassralab.ratelimiter.factory.TokenRateLimiterFactory;
import com.java.practice.interview.vassralab.ratelimiter.rate_limiter_entire_trafic.TokenRateLimiter;

public class RateLimiterEntireTrafficService {
    TokenRateLimiter bucketTokenLimiter;
    public RateLimiterEntireTrafficService(RateLimiterAlgo limiterType, RateLimiterConfig config) {
        // Initialize the rate limiter based on the provided type
        this.bucketTokenLimiter = TokenRateLimiterFactory.createRateLimiter(limiterType, config);
    }
    public boolean allowRequest() {
        return bucketTokenLimiter.allowRequest();
    }
}
