package com.java.practice.interview;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

/**
 * Utility class with small algorithms for demonstration:
 * 1) firstNegativeInWindow - returns the first negative integer in every sliding window of size k.
 *    Optimized to O(n) time using a deque to store indices of negative elements.
 * 2) shortestTransformationSequence - classic Word Ladder BFS implementation that returns the
 *    length of the shortest transformation sequence from beginWord to endWord using words from wordList.
 * Notes:
 * - The previous nested-loop approach for sliding windows had O(n*k) worst-case time.
 *   The deque approach reduces that to O(n).
 * - The word-ladder BFS explores words level by level and uses the provided word list as a dictionary.
 */
public class ShortestTransformationSequence {
    /**
     * Entry point demonstrating the two utilities.
     *
     */
    static void main() {
        // Example for firstNegativeInWindow
        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;

        // Expected output (first negative in each window of size 3):
        // [-1, -1, -7, -15, -15, 0]
        int[] output = firstNegativeInWindow(arr, k);
        System.out.println("First negatives in every window: " + Arrays.toString(output));
        // Example for shortestTransformationSequence (Word Ladder)
        String begin = "hit";
        String end = "cog";
        String[] wordList = {"hot", "dot", "dog", "lot", "log", "cog"};
        int ladderLength = shortestTransformationSequence(wordList, begin, end);
        System.out.println("Shortest transformation length from '" + begin + "' to '" + end + "': " + ladderLength);
    }

    /**
     * Returns an array where each element is the first negative integer in the corresponding
     * sliding window of size k. If a window does not contain a negative number, 0 is placed
     * for that window (matching the behavior of the original program).
     * Algorithm/Idea:
     * - Use a deque (double-ended queue) to keep indices of negative numbers in the current window.
     * - For each index i:
     *     - Remove indices from the front that are out of the current window (i - k + 1).
     *     - If arr[i] is negative, add its index to the back of the deque.
     *     - When the first full window ends (i >= k - 1), the first element of deque (if present)
     *       is the index of the first negative number for that window.
     * Time complexity: O(n) because each element is added/removed from deque at most once.
     * Space complexity: O(k) in worst case (deque may hold up to k indices).
     *
     * @param arr input integer array
     * @param k   window size (must be >= 1 and <= arr.length)
     * @return array of length (arr.length - k + 1) with the first negative of each window (or 0)
     * @throws IllegalArgumentException if input is invalid
     */
    public static int[] firstNegativeInWindow(int[] arr, int k) {
        if (arr == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }
        int n = arr.length;
        if (k <= 0 || k > n) {
            throw new IllegalArgumentException("Window size k must be between 1 and arr.length inclusive.");
        }

        int[] result = new int[n - k + 1];
        Deque<Integer> negIndices = new ArrayDeque<>(); // stores indices of negative numbers

        for (int i = 0; i < n; i++) {
            // Remove indices that are out of the current window [i-k+1 . i]
            while (!negIndices.isEmpty() && negIndices.peekFirst() < i - k + 1) {
                negIndices.pollFirst();
            }

            // If current element is negative, add its index
            if (arr[i] < 0) {
                negIndices.offerLast(i);
            }

            // When we have processed at least k elements, record the answer for this window
            if (i >= k - 1) {
                // window start index
                int windowStart = i - k + 1;
                if (negIndices.isEmpty()) {
                    result[windowStart] = 0; // no negative in this window
                } else {
                    // first negative is at the index at front of deque
                    result[windowStart] = arr[negIndices.peekFirst()];
                }
            }
        }

        return result;
    }

    /**
     * Computes the length of the shortest transformation sequence from beginWord to endWord,
     * using only intermediate words from wordList. Each step changes exactly one character and the
     * resulting word must be in wordList.
     * This is the classic "Word Ladder" BFS:
     * - Start from beginWord, BFS over all words reachable by one-letter transformations that exist in wordList.
     * - Track visited words to avoid revisiting.
     * - Level counter gives the transformation length.
     * Example:
     *   beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
     *   returns 5 (hit -> hot -> dot -> dog -> cog)
     * Time complexity:
     * - Let L be word length, N be number of words in the dictionary.
     * - Rough worst-case: O(N * 26 * L) because for each visited word we try 26 substitutions at each of L positions.
     *
     * @param wordList  array of available words (dictionary)
     * @param beginWord starting word
     * @param endWord   target word
     * @return length of shortest transformation (number of words in the sequence) or 0 if no sequence exists
     */

    // time complexity: O(N * 26 * L) where N is the number of words in wordList and L is the length of each word
    // space complexity: O(N) for the queue and visited set
    public static int shortestTransformationSequence(String[] wordList, String beginWord, String endWord) {
        if (beginWord == null || endWord == null || wordList == null) {
            return 0;
        }

        Set<String> dict = new HashSet<>(Arrays.asList(wordList));
        if (!dict.contains(endWord)) {
            // If target isn't in dictionary, no valid transformation per typical problem spec
            return 0;
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();

        queue.offer(beginWord);
        visited.add(beginWord);
        int level = 1; // beginWord counts as level 1

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String current = queue.poll();

                assert current != null;
                if (current.equals(endWord)) {
                    return level;
                }

                // Generate all possible one-letter transformations
                char[] arr = current.toCharArray();
                for (int pos = 0; pos < arr.length; pos++) {
                    char original = arr[pos];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        arr[pos] = c;
                        String candidate = new String(arr);
                        if (dict.contains(candidate) && !visited.contains(candidate)) {
                            visited.add(candidate);
                            queue.offer(candidate);
                        }
                    }
                    arr[pos] = original; // restore
                }
            }
            level++;
        }

        // No transformation found
        return 0;
    }
}
