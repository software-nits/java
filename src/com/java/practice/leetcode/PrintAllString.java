package com.java.practice.leetcode;

public class PrintAllString {
    static void main() {
        String s = "abc";
        method(s,0);
    }

    private static void method(String s, int i) {
        if(i==s.length()) System.out.println(s);
        for(int j=i;j<s.length();j++){
            char[] chars = s.toCharArray();
            char temp = chars[i];
            chars[i]=chars[j];
            chars[j]=temp;
            method(new String(chars),i+1);
            temp = chars[i];
            chars[i]=chars[j];
            chars[j]=temp;
        }
    }
}
