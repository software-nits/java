package com.java.practice.leetcode;

public class BinaryWithoutConsecutiveZeros {
    static void main() {
        int length = 6;
        int withZeros = 1;
        int withOnes = 1;
        for (int i=2;i<length+1;i++){
            int temp0 = withOnes;
            int temp1 = withOnes+withZeros;
            withZeros = temp0;
            withOnes = temp1;
        }
        System.out.println(withZeros+withOnes);
    }
}
