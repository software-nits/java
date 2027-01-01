package com.java.practice.concurrent;

import java.util.Arrays;
import java.util.List;

public class ConcurrentModificationExample {
    static void main() {
        List<String> names = Arrays.asList("rajnish", "kunal", "manish", "ravi");
        names.forEach(name -> {
            System.out.println("List Value:" + name);
            if (name.equals("kunal"))
                names.remove(name);
            System.out.println("List Value:");
        });
    }
}
