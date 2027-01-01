package com.java.practice.leetcode;

import java.util.HashMap;
import java.util.Map;

/**
 * FindIndices
 *
 * <p>Solve the "Contains Duplicate II" style problem: determine whether the array contains
 * two distinct indices i and j such that array[i] == array[j] and |i - j| <= k.
 *
 * <p>Approach:
 * - Use a HashMap<Integer,Integer> to store the most recent index for each value seen.
 * - Iterate the array once; for each element, if we've seen the same value before, check
 *   whether the difference between current index and stored index is <= k. If yes, return true.
 * - If the difference is greater than k, update the stored index to the current index (we only
 *   need the most recent occurrence).
 *
 * <p>Time complexity: O(n) where n is array.length (each element processed once).
 * Space complexity: O(m) where m is the number of distinct values in the array (map size).
 *
 * <p>Edge cases:
 * - Empty array or array of length 1 -> cannot have a duplicate pair -> false.
 * - Negative or zero k: when k < 0, the condition |i-j| <= k is impossible so always false;
 *   when k == 0, we look for duplicates at the same index (impossible) -> false.
 *   (Current code implicitly handles these because differences will be non-negative.)
 *
 * <p>Notes:
 * - This implementation keeps the map entry updated to the latest index for a value so we
 *   always compare with the closest previous occurrence (maximizing chance to meet |i-j| <= k).
 * - Example inputs are provided in commented lines and can be swapped for testing.
 */
public class FindIndices {
    /**
     * Main runner for quick manual tests.
     *
     * <p>Example:
     * - array = {1,2,3,1}, k = 3 -> true  (indices 0 and 3)
     * - array = {1,0,1,1}, k = 1 -> true  (indices 2 and 3)
     * - array = {1,2,3,1,2,3}, k = 2 -> false
     *
     * <p>This method prints "true" if there exists a pair (i, j) with same value and
     * |i - j| <= k, otherwise prints "false".
     *
     * @param args unused
     */
    public static void main(String[] args) {
        int [] array = {1,2,3,1};
        int k =3;
        // Uncomment alternate test cases:
        // int [] array = {1,0,1,1};
        // int k =1;
        // int [] array = {1,2,3,1,2,3};
        // int k =2;

        // Map from value -> last index where this value was seen
        Map<Integer,Integer> map = new HashMap<>();

        // Iterate through array and check for a previous occurrence within distance k
        for(int i = 0; i < array.length; i++){
            int val = array[i];

            if(map.containsKey(val)){
                int prevIndex = map.get(val);
                // If difference <= k, we found valid pair
                if(Math.abs(prevIndex - i) <= k){
                    System.out.println("true");
                    return;
                } else {
                    // Previous occurrence is too far; update to current index
                    map.put(val, i);
                }
            } else {
                // First time seeing this value; store its index
                map.put(val, i);
            }
        }

        // No pair found that satisfies the condition
        System.out.println("false");
    }
}