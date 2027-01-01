package com.java.practice.leetcode;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abgchabchbb"));
//        System.out.println(lengthOfLongestSubstring("abcadbcbb"));
    }
    public static int lengthOfLongestSubstring(String s) {
        int end=0;
        int st=0;
        int result=0;
        int start=0;
        int [] array = new int[256];
        for(int i=0;i<s.length();i++){
            if(array[s.charAt(i)]!=0){
                while(s.charAt(start)!=s.charAt(i)) array[s.charAt(start++)]--;
                array[s.charAt(start++)]--;
            }else if(result<i-start+1) {
                result = i - start + 1;
                // print string
                end = i;
                st = start;
            }
            array[s.charAt(i)]++;
        }
        System.out.println(st+" "+start);
        System.out.println(s.substring(st,end+1));
        return result;
    }
    public static int lengthOfLongestSubstring1(String s) {
        if(s.length()==1) return 1;
        int result=0;
        int start=0;
        Set<Character> set = new HashSet<>();
        for(int i=0;i<s.length();i++){
            if(!set.add(s.charAt(i))){
                if(s.charAt(start)==s.charAt(i)) {
                    start++;
                    continue;
                }
                while(s.charAt(start)!=s.charAt(i)) {
                    set.remove(s.charAt(start));
                    start++;
                }
                start++;
            }else if(result<i-start+1) result =i-start+1;
        }
        return result;
    }
}
