package com.java.practice.leetcode;

public class LengthOfLongestSubstring {
    static void main() {
        System.out.println(lengthOfLongestSubstring("asdfgigwerwth"));
    }
    // Given a string s, find the length of the longest substring without repeating characters.
    public static int lengthOfLongestSubstring(String s) {
        int max = 0;
        if(s.isEmpty()) return max;
        int [] array = new int [256];
        int start=0;
        for(int i=0;i<s.length();i++){
            if( array[s.charAt(i)] == 0){
                array[s.charAt(i)] = 1;
                max = Math.max(max,i-start+1);
            }else{
                while(s.charAt(start++)!=s.charAt(i)) array[s.charAt(start-1)] = 0;
            }
        }
        return max;
    }
}
