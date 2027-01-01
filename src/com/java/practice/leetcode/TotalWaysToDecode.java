package com.java.practice.leetcode;

public class TotalWaysToDecode {
    public static void main(String[] args) {
        String decode = "12890485994";
        System.out.println(decode.charAt(0)+"");
        System.out.println(decode.substring(1,3));
        System.out.println(decode.substring(1,3).compareTo("26"));
        int [] dp = new int[decode.length()];
        dp[0]=1;
        int total = 0;
        for (int i=1;i<dp.length;i++){
            if (decode.charAt(i)!='0'){
                dp[i] = dp[i-1];
            }
            if (decode.charAt(i-1)!='0' && decode.substring(i-1,i+1).compareTo("26")<=0){
                dp[i] = dp[i-1];
            }
        }
        System.out.println(dp[decode.length()-1]);
    }
}
