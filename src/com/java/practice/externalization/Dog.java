package com.java.practice.externalization;

import java.io.Serializable;

public class Dog implements Serializable {
    private final Long serialVersionUID=1L;
    private String name;
    private String name1;

    public Dog(String name) {
        this.name = name;
    }
}
