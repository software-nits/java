package com.java.practice.exception;

import java.io.FileNotFoundException;
import java.io.IOException;

public class ChildExc extends ParentExc{

    @Override
    public void exceptionCheck() throws FileNotFoundException {
        System.out.println("in child method.........");
    }

    @Override
    public void exceptionCheck2() throws RuntimeException{
        System.out.println("in child method2.........");
    }

}
