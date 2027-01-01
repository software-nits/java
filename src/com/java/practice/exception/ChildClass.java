package com.java.practice.exception;

public class ChildClass extends CustomException{
    @Override
    public void method(String name){
        System.out.println("from child class "+name);
    }

}
