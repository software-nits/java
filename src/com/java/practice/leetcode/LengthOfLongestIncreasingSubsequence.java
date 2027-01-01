package com.java.practice.leetcode;

public class LengthOfLongestIncreasingSubsequence {
    static void main() {
        int[] nums = {10,9,2,5,31,7,101,18};
        System.out.println(lengthOfLIS(nums));
    }

    private static int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        int maxLength = 1;
        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) dp[i] = Math.max(dp[i], dp[j] + 1);
            }
            maxLength = Math.max(maxLength, dp[i]);
        }
        return maxLength;
    }
    public int lengthOfLISM(int[] nums) {
        int [] LIS = new int[nums.length];
        for(int i=1;i<nums.length;i++){
            for(int j=0;j<i;j++){
                if(nums[i]>nums[j] && LIS[j]+1>LIS[i]) LIS[i]++;
            }
        }
        int maxLength =0;
        for(int i=0;i<nums.length;i++) if(LIS[i]>maxLength) maxLength = LIS[i];
        return ++maxLength;
    }
}
