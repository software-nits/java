package com.java.practice.leetcode;

/**
 * Given a signed 32-bit integer x, return x with its digits reversed.
 * If reversing x causes the value to go outside the signed 32-bit integer range [-231, 231 - 1], then return 0.
 * Assume the environment does not allow you to store 64-bit integers (signed or unsigned).
 */
public class ReverseInteger {
    public static void main(String[] args) {
        int result = reverse(-123);
        System.out.println(result);
    }

    public static int reverse(int x) {
        int rev = 0;
        while (x != 0) {
            if ((x>0)&&(rev > (Integer.MAX_VALUE - x % 10)/ 10) || rev < Integer.MIN_VALUE / 10) return 0;
            rev = rev * 10 + x % 10;
            x /= 10;
        }
        return rev;
    }
}
