package com.java.practice.jvm_warmup;

import com.java.practice.leetcode.LongestPalindromicSubstring;

public class MainApplication {
    static {
        long start = System.nanoTime();
        ManualClassLoader.load();
        long end = System.nanoTime();
        System.out.println("Warm Up time : " + (end - start));
    }
//    Warm Up time     : 4678333
//    Total time taken : 464333
//    Total time taken : 27834
    static void main() {
        long start = System.nanoTime();
        LongestPalindromicSubstring longestPalindromicSubstring = new LongestPalindromicSubstring();
        longestPalindromicSubstring.longestPalindrome("aaaaaaaaaaaaaa");
        long end = System.nanoTime();
        System.out.println("Total time taken : " + (end - start));
    }
}
