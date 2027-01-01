package com.java.practice.leetcode;

import java.util.LinkedList;
import java.util.Queue;

public class DivideTwoIntegers {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        queue.offer("");
        int dividend= -2147483648;
        int sign =-1;
        System.out.println(divide(-2147483648, 2));
//        System.out.println((dividend+1)*sign);
    }
    public static int divide(int dividend, int divisor) {
        boolean flag =false;
        int sign = 1;
        if(dividend<0){
            sign=-1;
            if(dividend==Integer.MIN_VALUE){
                dividend= (dividend+1)*sign;
            }else dividend= sign*dividend;
        }

        if(divisor<0){
            sign=-1*sign;
            divisor= -1*divisor;
        }else flag = true;
        // if(dividend<0 && divisor<0) sign=1;
        int output = 0;
        while(dividend>=divisor){
            dividend = dividend-divisor;
            output++;
        }
//        if(flag &&(++dividend==divisor)){
//            return output-1;
//        }
        return sign*output;
    }
}
