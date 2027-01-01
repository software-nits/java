package com.java.practice.interview.vassralab.ratelimiter.servcie;

import com.java.practice.interview.vassralab.ratelimiter.constants.RateLimiterAlgo;
import com.java.practice.interview.vassralab.ratelimiter.dto.User;
import com.java.practice.interview.vassralab.ratelimiter.rate_limiter_user_specific.RateLimiter;
import com.java.practice.interview.vassralab.ratelimiter.config.RateLimiterConfig;
import com.java.practice.interview.vassralab.ratelimiter.constants.UserTire;
import com.java.practice.interview.vassralab.ratelimiter.factory.RateLimiterFactory;

import java.util.HashMap;
import java.util.Map;

public class RateLimiterService {
    Map<UserTire, RateLimiter> rateLimiters = new HashMap<>();

    public RateLimiterService(RateLimiterAlgo rateLimiterAlgoType) {
        rateLimiters.put(UserTire.FREE, RateLimiterFactory.createRateLimiter(rateLimiterAlgoType, new RateLimiterConfig(10, 60)));
        rateLimiters.put(UserTire.PREMIUM, RateLimiterFactory.createRateLimiter(rateLimiterAlgoType, new RateLimiterConfig(100, 60)));
    }

    public boolean allowRequest(User user) {
        RateLimiter rateLimiter = rateLimiters.get(user.getUserTire());
        if (rateLimiter != null) {
            return rateLimiter.allowRequest(user.getUserId());
        }
        throw new IllegalArgumentException("Unknown user tire: " + user.getUserTire());
    }
}
