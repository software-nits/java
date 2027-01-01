package com.java.practice.jvm_warmup;

import com.java.practice.leetcode.LongestPalindromicSubstring;

public class ManualClassLoader {

    protected static void load() {
        for (int i = 0; i < 100000; i++) {
            LongestPalindromicSubstring longestPalindromicSubstring = new LongestPalindromicSubstring();
            longestPalindromicSubstring.longestPalindrome("a");
        }
    }
}
