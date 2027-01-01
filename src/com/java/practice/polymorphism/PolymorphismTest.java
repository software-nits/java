package com.java.practice.polymorphism;

import java.io.IOException;

public class PolymorphismTest {
    public static void main(String[] args) throws Exception {
        Parent parent = new Child();
        parent.m1();
        parent.m2();
    }
}
