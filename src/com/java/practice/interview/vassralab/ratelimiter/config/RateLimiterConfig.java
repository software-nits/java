package com.java.practice.interview.vassralab.ratelimiter.config;

public class RateLimiterConfig {
    private final int maxTokens;
    private final int windowSizeInSeconds;

    public RateLimiterConfig(int maxTokens, int windowSizeInSeconds) {
        this.maxTokens = maxTokens;
        this.windowSizeInSeconds = windowSizeInSeconds;
    }

    public int getMaxTokens() {
        return maxTokens;
    }

    public int getWindowSizeInSeconds() {
        return windowSizeInSeconds;
    }
}
