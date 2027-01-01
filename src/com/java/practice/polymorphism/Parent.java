package com.java.practice.polymorphism;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Parent {
    void m1(){
        System.out.println("parent m1");
    }
    public void m2() throws IOException {
        System.out.println("parent m1");
        FileOutputStream fileOutputStream = new FileOutputStream(new File("a"));
    }
}
