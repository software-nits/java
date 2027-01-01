package com.java.practice.leetcode;

import java.util.Arrays;
import java.util.List;

public class Reverse {
    public static void main(String[] args) {
        List<Character> list = Arrays.asList('1','2');
        int a = '0';
        int b = '1';
        int c = 'a';
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
//        System.out.println(reverse(1534236469));
    }
    public static int reverse(int x) {
        int output=0;
        // if(x==0) return output;
        int temp=x;
        while(temp!=0) {
            if(output+1>(Math.pow(2,31)-1-temp%10)/10) return 0;
            output=output*10+temp%10;
            temp=temp/10;

        }

        return output;
    }
}
