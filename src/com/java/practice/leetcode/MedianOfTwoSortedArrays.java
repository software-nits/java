package com.java.practice.leetcode;

/**
 * MedianOfTwoSortedArrays
 *
 * <p>Provides an implementation to find the median of two sorted arrays. This solves the classic
 * LeetCode problem "Median of Two Sorted Arrays" with time complexity O(log(min(m, n))) where m
 * and n are the lengths of the two input arrays.
 *
 * <p>Approach (high level):
 * - Binary-search on the smaller array to find a partition such that all elements on the left of
 *   the combined partition are less than or equal to all elements on the right.
 * - Use border values (-infinity / +infinity) to handle empty partitions cleanly.
 * - If the total length is odd, median is max(left partition); if even, median is average of
 *   max(left partition) and min(right partition).
 *
 * <p>Edge cases handled:
 * - One or both arrays empty.
 * - Arrays of different lengths.
 * - Duplicate values and negative values.
 *
 * <p>Time complexity: O(log(min(m, n)))
 * Space complexity: O(1)
 */
public class MedianOfTwoSortedArrays {

    /**
     * Find the median of two sorted arrays.
     *
     * @param nums1 first sorted array (maybe empty)
     * @param nums2 second sorted array (maybe empty)
     * @return median as a double
     */
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Ensure nums1 is the smaller array to minimize binary search range
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int totalLeft = (m + n + 1) / 2; // number of elements in left partition

        int left = 0;
        int right = m; // binary search over how many elements taken from nums1 into left partition

        while (left <= right) {
            int i = (left + right) / 2; // elements from nums1 in left partition
            int j = totalLeft - i; // elements from nums2 in left partition

            // Use sentinel values for easy comparisons when partition is at array boundary
            int nums1LeftMax = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int nums1RightMin = (i == m) ? Integer.MAX_VALUE : nums1[i];

            int nums2LeftMax = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int nums2RightMin = (j == n) ? Integer.MAX_VALUE : nums2[j];

            // Check if we found correct partition
            if (nums1LeftMax <= nums2RightMin && nums2LeftMax <= nums1RightMin) {
                // Correct partition
                if (((m + n) % 2) == 1) {
                    // Odd total length -> median is max of left side
                    return Math.max(nums1LeftMax, nums2LeftMax);
                } else {
                    // Even total length -> median is average of max(left side) and min(right side)
                    double leftMax = Math.max(nums1LeftMax, nums2LeftMax);
                    double rightMin = Math.min(nums1RightMin, nums2RightMin);
                    return (leftMax + rightMin) / 2.0;
                }
            } else if (nums1LeftMax > nums2RightMin) {
                // nums1's left side too big -> move partition left
                right = i - 1;
            } else {
                // nums2's left side too big (or nums1RightMin < nums2LeftMax) -> move partition right
                left = i + 1;
            }
        }

        // Should never reach here if inputs are valid sorted arrays
        throw new IllegalArgumentException("Input arrays are not sorted or invalid");
    }

    /**
     * Small main method with quick sanity tests. Not a substitute for unit tests.
     * Prints expected vs actual for a few sample cases.
     */
    static void main() {
        MedianOfTwoSortedArrays solver = new MedianOfTwoSortedArrays();

        int[] a1 = {1, 3};
        int[] b1 = {2};
        System.out.println("Median of {1,3} and {2} -> expected 2.0, got: " + solver.findMedianSortedArrays(a1, b1));

        int[] a2 = {1, 2};
        int[] b2 = {3, 4};
        System.out.println("Median of {1,2} and {3,4} -> expected 2.5, got: " + solver.findMedianSortedArrays(a2, b2));

        int[] a3 = {};
        int[] b3 = {1};
        System.out.println("Median of {} and {1} -> expected 1.0, got: " + solver.findMedianSortedArrays(a3, b3));

        int[] a4 = {0, 0};
        int[] b4 = {0, 0};
        System.out.println("Median of {0,0} and {0,0} -> expected 0.0, got: " + solver.findMedianSortedArrays(a4, b4));

        int[] a5 = {1, 2, 3};
        int[] b5 = {4, 5, 6, 7, 8};
        System.out.println("Median of {1,2,3} and {4,5,6,7,8} -> expected 4.0, got: " + solver.findMedianSortedArrays(a5, b5));
    }
}
