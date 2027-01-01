package com.java.practice.kadane;

public class KadaneAlgorithm {
    // Given an array of integers, find the contiguous subarray (containing at least one number)
    // which has the largest sum and return its sum.
    static void main() {
//        int[] array = {5, -3, 2, 4, -5, 9, -3, 2};
        int[] array = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(maxSubArray(array));
        int maxSum=0;
        int maxSoFar=0;
        for (int value : array) {
            maxSoFar = maxSoFar + value;
            if (maxSoFar > maxSum) maxSum = maxSoFar;
            if (maxSoFar < 0) maxSoFar = 0;
        }
        System.out.println(maxSum);
    }

    public static int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }
}
