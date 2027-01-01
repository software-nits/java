package com.java.practice.leetcode;

import java.util.HashMap;
import java.util.Map;

public class ContiguousArray {
    static void main() {
        int [] array = {0,1,1,1,1,1,0,0,0};
        System.out.println(findMaxLength(array));
    }

    // find the maximum length of contiguous array with equal number of 0 and 1
    private static int findMaxLength(int[] nums) {
        int sum =0;
        int length =0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
            sum += nums[i]==0?-1:1;
            if(map.containsKey(sum)){
                length = Math.max(i-map.get(sum),length);
            }else map.put(sum, i);
        }
        return length;
    }
}
