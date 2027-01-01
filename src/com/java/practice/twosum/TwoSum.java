package com.java.practice.twosum;

import java.util.HashMap;
import java.util.Map;

/**
 * Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
 *
 * You may assume that each input would have exactly one solution, and you may not use the same element twice.
 *
 * You can return the answer in any order.
 */
public class TwoSum {
    public static void main(String[] args) {
        int [] array = {3,4,5,7,8};
        int target = 12;
        int[] arr = twoSum(array, target);
        System.out.println(arr[0]+" "+arr[1]);
    }
    private static int[] twoSum(int[] nums, int target) {
        int [] array = new int [2];
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int rem = target-nums[i];
            if(map.containsKey(rem)){
                array[0]=map.get(rem);
                array[1]=i;
                break;
            } else map.put(nums[i],i);
        }
        return array;
    }
}
