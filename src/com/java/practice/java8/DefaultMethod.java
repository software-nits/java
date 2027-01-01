package com.java.practice.java8;

public class DefaultMethod implements DefaultMethod2Interface,DefaultMethodInterface{

    static void main() {
        DefaultMethod defaultMethod = new DefaultMethod();
        DefaultMethod2Interface defaultMethod2Interface = new DefaultMethod();
        defaultMethod2Interface.print();
        defaultMethod.print();
        defaultMethod.print2();
        defaultMethod.print1();
        DefaultMethodInterface.print3();

    }
    @Override
    public void print() {
        DefaultMethodInterface.super.print();
        System.out.println("default method");
    }
}
