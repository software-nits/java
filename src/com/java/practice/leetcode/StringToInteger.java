package com.java.practice.leetcode;

/**
 * Implement the myAtoi(string s) function, which converts a string to a 32-bit signed integer.
 * The algorithm for myAtoi(string s) is as follows:
 * Whitespace: Ignore any leading whitespace (" ").
 * Signedness: Determine the sign by checking if the next character is '-' or '+', assuming positivity is neither present.
 * Conversion: Read the integer by skipping leading zeros until a non-digit character is encountered or the end of the string is reached. If no digits were read, then the result is 0.
 * Rounding: If the integer is out of the 32-bit signed integer range [-231, 231 - 1], then round the integer to remain in the range. Specifically, integers less than -231 should be rounded to -231, and integers greater than 231 - 1 should be rounded to 231 - 1.
 * Return the integer as the final result.
 */
public class StringToInteger {
    public static void main(String[] args) {
        int result = myAtoi("-042");
        System.out.println(result);
    }
    public static int myAtoi(String s) {
        int result=0;
        int i=0;
        int sign = 1;
        while(s.length()>i && s.charAt(i)==' ') i++;
        if(s.length()>i && (s.charAt(i)=='-' || s.charAt(i)=='+')) sign = s.charAt(i++)=='-'?-1:1;
        while(s.length()>i && s.charAt(i)=='0') i++;
        while (i<s.length() && (s.charAt(i)>='0' && s.charAt(i)<='9')){
            if ( sign>0 && (result > (Integer.MAX_VALUE - (s.charAt(i)-'0'))/ 10)) return Integer.MAX_VALUE;
            if ( sign<0 && (result > (Integer.MAX_VALUE - (s.charAt(i)-'0'))/ 10)) return Integer.MIN_VALUE;
            result = result*10 + s.charAt(i++)-'0';
        }
        return sign*result;
    }

}
