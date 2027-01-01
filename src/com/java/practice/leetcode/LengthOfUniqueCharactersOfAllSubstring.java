package com.java.practice.leetcode;

import java.util.HashMap;
import java.util.Map;

public class LengthOfUniqueCharactersOfAllSubstring {
    public static void main(String[] args) {
        String str = "ABA";
        System.out.println(sumOfAllSubString(str));
    }
    public static int sumOfAllSubString(String str) {
        int sum=0;
        for(int i =0;i<str.length();i++){
            for(int k =i+1;k<str.length()+1;k++){
                sum = sum + getSum(str.substring(i,k));
            }
        }
        return sum;
    }
    private static int getSum(String substring) {
        int sum =0;
        Map<Character,Integer> map = new HashMap<>();
        for(char ch: substring.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(Map.Entry<Character,Integer> entry: map.entrySet()){
            if(entry.getValue()==1) sum++;
        }
        System.out.println(substring+" "+sum);
        return sum;
    }

}
