package com.java.practice.interview.vassralab.ratelimiter.factory;

import com.java.practice.interview.vassralab.ratelimiter.constants.RateLimiterAlgo;
import com.java.practice.interview.vassralab.ratelimiter.rate_limiter_user_specific.impl.BucketRateLimiter;
import com.java.practice.interview.vassralab.ratelimiter.rate_limiter_user_specific.RateLimiter;
import com.java.practice.interview.vassralab.ratelimiter.config.RateLimiterConfig;
import com.java.practice.interview.vassralab.ratelimiter.rate_limiter_user_specific.impl.SlidingWindowRateLimiter;

public class RateLimiterFactory {

    public static RateLimiter createRateLimiter(RateLimiterAlgo type, RateLimiterConfig config) {
        if (RateLimiterAlgo.BUCKET_TOKEN == type) {
            return new BucketRateLimiter(config);
        } else if (RateLimiterAlgo.SLIDING_WINDOW == type) {
            return new SlidingWindowRateLimiter(config);
        } else {
            throw new IllegalArgumentException("Unknown rate limiter type: " + type.name());
        }
    }
}
