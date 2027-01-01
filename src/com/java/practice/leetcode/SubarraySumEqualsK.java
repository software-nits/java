package com.java.practice.leetcode;

import java.util.HashMap;
import java.util.Map;

public class SubarraySumEqualsK {
    static void main() {
        int [] array = {1,2,-1,1,3,-2,2};
        int sum = 3;
        int prefixSum=0;
        int totalCount=0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        for (int j : array) {
            prefixSum += j;
            if (map.containsKey(prefixSum - sum)) {
                totalCount += map.get(prefixSum - sum);
            }
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        System.out.println(totalCount);
    }
}
