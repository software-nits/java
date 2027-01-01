package com.java.practice.java8;

public interface DefaultMethodInterface {
    default void print(){
        System.out.println("default method interface");
    }
    default void print1(){
        System.out.println("default method interface");
    }
    static void print3(){
        System.out.println("default method interface");
    }
}
