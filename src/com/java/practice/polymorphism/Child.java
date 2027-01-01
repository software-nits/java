package com.java.practice.polymorphism;

import java.io.FileNotFoundException;

public class Child extends Parent{
    public void m1() throws IndexOutOfBoundsException{
        System.out.println("child m1");
    }
    public void m2() throws FileNotFoundException {
        System.out.println("child m2");
    }
}
