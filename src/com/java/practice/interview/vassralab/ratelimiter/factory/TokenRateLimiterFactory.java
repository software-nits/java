package com.java.practice.interview.vassralab.ratelimiter.factory;

import com.java.practice.interview.vassralab.ratelimiter.config.RateLimiterConfig;
import com.java.practice.interview.vassralab.ratelimiter.constants.RateLimiterAlgo;
import com.java.practice.interview.vassralab.ratelimiter.rate_limiter_entire_trafic.TokenRateLimiter;
import com.java.practice.interview.vassralab.ratelimiter.rate_limiter_entire_trafic.impl.BucketTokenLimiter;

public class TokenRateLimiterFactory {
    public static TokenRateLimiter createRateLimiter(RateLimiterAlgo type, RateLimiterConfig config) {
        if (RateLimiterAlgo.BUCKET_TOKEN == type) {
            return new BucketTokenLimiter(config);
        }
        // Add more rate limiter types as needed
        throw new IllegalArgumentException("Unknown rate limiter type: " + type.name());
    }
}
