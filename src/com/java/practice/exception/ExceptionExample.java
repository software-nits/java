package com.java.practice.exception;

import java.io.IOException;

public class ExceptionExample {
    public static void main(String[] args) throws Exception {
        ParentExc parentExc = new ChildExc();
        parentExc.exceptionCheck();
    }
}
