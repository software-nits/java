package com.java.practice.leetcode;

public class LongestPalindromicSubstring {
    public static void main(String[] args) {
        long start = System.nanoTime();
        System.out.println(new LongestPalindromicSubstring().longestPalindrome("aaaaaa"));
        long end = System.nanoTime();
        System.out.println("Warm Up time : " + (end - start));
    }
    public String longestPalindrome(String s) {
        int result=0;
        int start=0;
        int end=0;
        for(int i=0;i<s.length();i++){
            int left=i;
            int right=i;
            while(--left>=0 && ++right<s.length() && s.charAt(left)==s.charAt(right)){
                if(right-left+1>result){
                    start=left;
                    end=right;
                    result=right-left+1;
                }
            }
            left=i;
            right=i;
            while(--left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
                if(right-left+1>result){
                    start=left;
                    end=right;
                    result=right-left+1;
                }
                right++;
            }

        }
        return s.substring(start,end+1);
    }
}
