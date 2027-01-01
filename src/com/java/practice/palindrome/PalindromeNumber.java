package com.java.practice.palindrome;

/**
 * Given an integer x, return true if x is a
 * palindrome and false otherwise.
 */
public class PalindromeNumber {
    public static void main(String[] args) {
        int number = 1211210;
        System.out.println(checkPalindromeNumber(number));
    }

    private static boolean checkPalindromeNumber(int number) {
        int temp = number;
        int rev = 0;
        while (temp>0){
            rev = rev*10+temp%10;
            temp=temp/10;
        }
        System.out.println(rev);
        return rev==number;
    }
}
