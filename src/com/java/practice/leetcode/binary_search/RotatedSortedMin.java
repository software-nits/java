package com.java.practice.leetcode.binary_search;

public class RotatedSortedMin {
    static void main() {
        int[] array = {7,8,9,12,1,2,3,4,5,6};
        System.out.println(findMin(array));
        System.out.println(findMax(array));
    }
    private static int findMin(int[] nums) {
        int l=0,r = nums.length-1;
        while(l<r)
            if(nums[(l+r)/2]>nums[r]) l=1+ (l+r)/2;
            else r=(l+r)/2;
        return nums[l];
    }
    private static int findMax(int[] nums) {
        int l=0,r = nums.length-1;
        while(l<r)
            if(nums[(l+r+1)/2]>nums[l]) l=(l+r+1)/2;
            else r=(l+r+1)/2-1;
        return nums[l];
    }

    private static int findMin1(int[] array) {
        if (array == null || array.length == 0) return -1;
        int start = 0;
        int end = array.length - 1;
        int min =Integer.MAX_VALUE;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (array[start] <= array[mid]) {
                min =Math.min(min,array[start]);
                start = mid + 1;
            }else  {
                min = Math.min(min,array[mid]);
                end = mid - 1;
            }
        }
        return min;
    }
}
