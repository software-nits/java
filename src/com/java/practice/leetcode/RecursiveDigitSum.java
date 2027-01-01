package com.java.practice.leetcode;

public class RecursiveDigitSum {
    static void main() {
        int number = 199;
        while (number>9){
            int temp = number;
            int sum = 0;
            while (temp>0) {
                sum += temp % 10;
                temp /= 10;
            }
            number = sum;
        }
        System.out.println(number);
    }
}
