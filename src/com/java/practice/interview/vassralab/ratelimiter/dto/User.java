package com.java.practice.interview.vassralab.ratelimiter.dto;

import com.java.practice.interview.vassralab.ratelimiter.constants.UserTire;

public class User {
    private String userId;
    private UserTire userTire;

    public User(String userId, UserTire userTire) {
        this.userId = userId;
        this.userTire = userTire;
    }

    public String getUserId() {
        return userId;
    }

    public UserTire getUserTire() {
        return userTire;
    }
}
