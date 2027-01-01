package com.java.practice.leetcode.binary_search;

public class BinarySearch {
    static void main() {
        int [] nums = {0,1,2,4,5,6,7};
        int target = 16;
        System.out.println(search(nums, target));
    }

    private static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (target < nums[mid]) right = mid - 1;
            else left = mid + 1;
        }
        return -1;
    }
}
