package com.java.practice.exception;

import java.io.FileNotFoundException;
import java.io.IOException;

public class ParentExc {
    public void exceptionCheck() throws Exception {
        System.out.println("in parent method.........");
    }
    public void exceptionCheck2() throws IOException{
        System.out.println("in parent method2.........");
    }

    public static void main(String[] args) throws Throwable {
        ParentExc parentExc = new ParentExc();
        parentExc.exceptionCheck();
    }

}
