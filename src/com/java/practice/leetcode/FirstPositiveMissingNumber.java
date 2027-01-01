package com.java.practice.leetcode;

public class FirstPositiveMissingNumber {
    static void main() {
        int [] array = {1, 3, -5, 4, 9};

        for (int i=0; i < array.length; i++) {
            if (array[i] < array.length+1 && array[i] > 0 && array[i] != i+1) {
                int index = array[i] - 1;
                int temp = array[index];
                array[index] = array[i];
                array[i--] = temp;
            }
        }
        for (int i=0; i < array.length; i++) {
            if (array[i]!=i+1) {
                System.out.println(i+1);
                return;
            }
        }
    }
}
