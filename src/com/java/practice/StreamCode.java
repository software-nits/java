package com.java.practice;

import java.util.stream.IntStream;

public class StreamCode {
    static void main() {
        int N = 30;
        IntStream.iterate(2, i -> i + 1).filter(num -> IntStream.rangeClosed(2, (int) Math.sqrt(num)).noneMatch(i -> num % i == 0)).limit(N).forEach(System.out::println);
//        Stream<Integer> stream = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10,11,12,13,14,15,16,17,18);
//        List<Integer> list = stream.filter(StreamCode::isPrime).toList();
//        System.out.println(list);
    }

    private static boolean isPrime(Integer num) {
        if (num <= 1) return false;
        return IntStream.rangeClosed(2, (int) Math.sqrt(num)).noneMatch(i -> num % i == 0);
    }
}
