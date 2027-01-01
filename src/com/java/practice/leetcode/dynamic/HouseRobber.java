package com.java.practice.leetcode.dynamic;

public class HouseRobber {
    static void main() {
        int[] nums = {2,7,9,3,1};
        int[] nums1 = {2,1,1,2};
        System.out.println(robM(nums));
    }
    private static int robM(int[] nums) {
        if(nums.length==1) return nums[0];
        if(nums.length==2) return Math.max(nums[0],nums[1]);
        int previous = nums[0];
        int current = Math.max(nums[0],nums[1]);
        for(int i=2;i<nums.length;i++){
            int temp = Math.max(previous+nums[i],current);
            previous = current;
            current=temp;
        }
        return current;
    }

    private static int rob(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        if (n == 1) return nums[0];
        int[] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < n; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }
        return dp[n - 1];
    }
}
