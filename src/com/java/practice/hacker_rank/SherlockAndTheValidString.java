package com.java.practice.hacker_rank;

import java.util.HashMap;
import java.util.Map;

public class SherlockAndTheValidString {
    static void main() {
        String str = "aabbccddeefghi";
        System.out.println(isValid(str));
    }

//    Sherlock considers a string to be valid if all characters of the string appear the same number of times.
//    It is also valid if he can remove just  character at  index in the string, and the remaining characters
//    will occur the same number of times. Given a string , determine if it is valid. If so, return YES,
//    otherwise return NO.
    private static String isValid(String s) {
        if(s.length()<3) return "YES";
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) map.put(ch, map.getOrDefault(ch, 0) + 1);
        int frequency = map.get(s.charAt(0));
        boolean sameFrequency = false;
        int first = 0;
        boolean sameFirst = true;
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if(entry.getValue()!=frequency){
                if (first==0) {
                    sameFirst = false;
                    first = entry.getValue();
                } else if (first!=entry.getValue()) return "NO";
                else sameFirst = true;
            }else sameFrequency = true;
        }
        if(sameFrequency){
            if (sameFirst) {
                if (first==0) return "YES";
                else return "NO";
            } else return "YES";
        } else {
            if(Math.abs(frequency-first)!=1) return "NO";
            else return "YES";
        }
    }
}
