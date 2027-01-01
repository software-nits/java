package com.java.practice.leetcode;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] words = {"flower", "flow", "flight"};
        System.out.println(longestCommonPrefix(words));
    }
    public static String longestCommonPrefix(String[] words) {
        if(words == null || words.length == 0) return "";
        int index = 1;
        while(true){
            char ch = ' ';
            if(words[0].length()>=index) ch = words[0].charAt(index-1);
            for(String word: words){
                if (word.length() < index || ch != word.charAt(index - 1)) {
                    return word.substring(0,index-1);
                }
            }
            index++;
        }
    }
}
