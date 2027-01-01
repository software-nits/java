package com.java.practice.interview.vassralab.ratelimiter;

import com.java.practice.interview.vassralab.ratelimiter.config.RateLimiterConfig;
import com.java.practice.interview.vassralab.ratelimiter.constants.RateLimiterAlgo;
import com.java.practice.interview.vassralab.ratelimiter.constants.UserTire;
import com.java.practice.interview.vassralab.ratelimiter.dto.User;
import com.java.practice.interview.vassralab.ratelimiter.servcie.RateLimiterEntireTrafficService;
import com.java.practice.interview.vassralab.ratelimiter.servcie.RateLimiterService;

public class Main {
    static void main() {
        RateLimiterService rateLimiterServiceUserSpecific = new RateLimiterService(RateLimiterAlgo.BUCKET_TOKEN);

        User user1 = new User("user1", UserTire.PREMIUM);
        User user2 = new User("user2", UserTire.FREE);

        for (int i = 0; i < 15; i++) {
            System.out.println("Request " + (i + 1) + " for user1: " + rateLimiterServiceUserSpecific.allowRequest(user1));
            System.out.println("Request " + (i + 1) + " for user2: " + rateLimiterServiceUserSpecific.allowRequest(user2));
        }

        RateLimiterEntireTrafficService entireTrafficService = new RateLimiterEntireTrafficService(RateLimiterAlgo.BUCKET_TOKEN, new RateLimiterConfig(10, 60));
        for (int i = 0; i < 15; i++) {
            System.out.println("Request for " + (i + 1) + " : " + entireTrafficService.allowRequest());
        }

    }
}
