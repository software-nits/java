package com.java.practice.leetcode;

import java.util.HashSet;
import java.util.Set;

public class LongestNonRepeatingString {
    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring1("aaa"));
    }
    private static int lengthOfLongestSubstring(String s) {
        int [] array = new int [26];
        int max = Integer.MIN_VALUE;
        int start = 0;
        int move = 0;
        int end = 0;
        for(int i = 0;i<s.length();i++){
            int temp = s.charAt(i)-'a';
            if(array[temp]==0) {
                array[temp]=1;
                if(max<i-move+1) {
                    max = i-move+1;
                    end = i;
                    start=move;
                }
            } else{
                if(max<i-move+1) {
                    max = i-move+1;
                    end = i;
                    start=move;
                }
                while(s.charAt(move)!=s.charAt(i)){
                    array[s.charAt(move++)-'a']=0;
                }
                array[temp]=0;
                move++;

            }
        }
        System.out.println(s.substring(start,end-1));
        return max-1;
    }
    private static int lengthOfLongestSubstring1(String s) {
        int [] array = new int [26];
        int max = Integer.MIN_VALUE;
        int start = 0;
        int move = 0;
        int end = 0;
        if(s.length()<2) {
            System.out.println(s.substring(start,end+1));
//            System.out.println(s.length());
            return s.length();
        }
        for(int i = 1;i<s.length();i++){
            if(array[s.charAt(i)-'a']!=0) {
                while(s.charAt(move)!=s.charAt(i)){
                    --array[s.charAt(move++)-'a'];
                }
                --array[move++];
            }
            ++array[s.charAt(i)-'a'];
            if(max<i-move+1) {
                max = i-move+1;
                end = i;
                start=move;
            }
        }
        System.out.println(s.substring(start,end+1));
        return max;
    }
    static void main1() {
        String s = "abgchabgchkbb";

        int result=0;
        Set<Character> set = new HashSet<>();
        int left=0;

        int start=0;
        int end=0;
        if(s.length()<2) {
            System.out.println(s.substring(start,end+1));
            System.out.println(s.length());
            return;
        }
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            while(set.contains(ch)){
                set.remove(s.charAt(left++));
            }
            set.add(ch);
            if (result<i-left+1) {
                start = left;
                end = i;
                result = i-left+1;
            }
//            result = Math.max(result, i-left+1);
        }

        System.out.println(s.substring(start,end+1));
        System.out.println(result);
    }
}
