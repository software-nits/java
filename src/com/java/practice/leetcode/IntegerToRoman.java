package com.java.practice.leetcode;

public class IntegerToRoman {
    public static void main(String[] args) {
        String result = intToRoman(123);
        System.out.println(result);
    }
    public static String intToRoman(int num) {
        String roman = "";
        int length = num+"".length();
        while (num > 0) {
            int po = (int) Math.pow(10, --length);
            int temp = (num / po)*po;
        }
        return roman;
    }

//    String roman = "";
//        while (num > 0) {
//        if (num % 3 == 0) {
//            roman += "M";
//            num -= 3;
//        }
//    }
}
