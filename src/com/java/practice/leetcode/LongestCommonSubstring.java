package com.java.practice.leetcode;

public class LongestCommonSubstring {
    public static void main(String[] args) {
        String s2= "ascfrded";
        String s1= "asdcfrdqeed";
        int ans=0;
        int [] prev = new int [s2.length()+1];
        int [] curr = new int [s2.length()+1];
        for(int i=1;i<s1.length();i++){
            for(int j=1;j<s2.length();j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    curr[j]=1+prev[j-1];
                    ans = Math.max(ans, curr[j]);
                }else curr[j]=0;
            }
            System.arraycopy(curr, 0, prev, 0, s2.length());
        }
        System.out.println(ans);
    }
}
