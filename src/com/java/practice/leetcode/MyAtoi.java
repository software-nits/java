package com.java.practice.leetcode;

import java.util.ArrayList;
import java.util.List;

public class MyAtoi {
    public static void main(String[] args) {
        System.out.println(myAtoi(" -23456"));
    }
    public static int myAtoi(String s) {
        List<Character> list = new ArrayList<>();
        list.add('1');
        list.add('2');
        list.add('3');
        list.add('4');
        list.add('5');
        list.add('6');
        list.add('7');
        list.add('8');
        list.add('9');
        list.add('0');
        boolean sign = true;
        int output =0;
        int i=0;
        if(s.isEmpty()) return 0;
        while(i<s.length()&&s.charAt(i)==' ') i++;
        if(i<s.length()&&s.charAt(i)=='-') {
            i++;
            sign = false;
        }else if(i<s.length()&&s.charAt(i)=='+') i++;
        while(i<s.length()&&s.charAt(i)=='0') i++;
        while(i<s.length()&&list.contains(s.charAt(i))) {
            if(output>(Math.pow(2,31)-1-s.charAt(i)+48)/10) {
                if(sign) return 2147483647;
                else return -2147483648;
            }
            if(output<(Math.pow(-2,31)-s.charAt(i)+48)/10) {
                if(sign) return 2147483647;
                else return -2147483648;
            }
            output = output*10+s.charAt(i++)-48;
        }
        if(sign) return output;
        else return -output;

    }

}
