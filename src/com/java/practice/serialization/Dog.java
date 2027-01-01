package com.java.practice.serialization;

import java.io.Serializable;

public class Dog implements Serializable {
    private final Long serialVersionUID=1L;
    private String name;

    public Dog(String name) {
        this.name = name;
    }
}
