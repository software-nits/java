package com.java.practice.interview;

import java.util.Arrays;
import java.util.TreeMap;

public class WalmartMaxCorrelation {
    // Given two arrays a and b of the same length, we want to maximize the sum of elements in b that are strictly
    // greater than their corresponding elements in a. We can rearrange the elements of b to achieve this.
    static void main() {
        int[] a = {1, 2, 3, 4, 5};
        int[] b = {5, 4, 3, 2, 6};

        long result = maxCorrelation(a, b);
        System.out.println("Expected 20, got: " + result); // prints: Expected 20, got: 20

        // Additional small tests
        System.out.println("Test2: " + maxCorrelation(new int[]{1,100}, new int[]{2,99})); // expects 99
    }

    public static long maxCorrelation(int[] a, int[] b) {
        if (a == null || b == null) return 0L;
        if (a.length != b.length) throw new IllegalArgumentException("Arrays must have same length");

        int n = a.length;
        // multiset of a-values (value -> count) to track available positions/values
        TreeMap<Integer, Integer> aCounts = new TreeMap<>();
        for (int v : a) {
            aCounts.put(v, aCounts.getOrDefault(v, 0) + 1);
        }

        // sort b descending
        Integer[] bSorted = new Integer[n];
        for (int i = 0; i < n; i++) bSorted[i] = b[i];
        Arrays.sort(bSorted, (x, y) -> Integer.compare(y, x)); // descending

        long sum = 0L;

        for (int i = 0; i < n; i++) {
            int bv = bSorted[i];
            // largest a strictly less than bv
            Integer key = aCounts.lowerKey(bv);
            if (key != null) {
                // assign bv to this a (consume one occurrence)
                int cnt = aCounts.get(key);
                if (cnt == 1) aCounts.remove(key);
                else aCounts.put(key, cnt - 1);

                sum += bv;
            }
            // else: bv cannot beat any remaining a, skip it
        }
        return sum;
    }
}

