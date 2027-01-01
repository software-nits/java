package com.java.practice.leetcode;

import java.util.*;

public class ShortestChainLen {
    static void main() {
        Set<String> D = new HashSet<>();
        D.add("koon");
        D.add("loon");
        D.add("poon");
        D.add("plee");
        D.add("same");
        D.add("poie");
        D.add("plie");
        D.add("poin");
        D.add("plea");
        String start = "toon";
        String target = "plea";
        System.out.print("Length of shortest chain is: " + shortestChainLen(start, target, D));
    }
    static int shortestChainLen(String start, String target, Set<String> D) {
        if(start.equals(target) || !D.contains(target)) return 0;
        int level = 0, wordLength = start.length();
        Queue<String> queue = new LinkedList<>();
        queue.add(start);
        while (!queue.isEmpty()) {
            ++level;
            int sizeOfQueue = queue.size();
            // Since the queue is being updated while it is being traversed so only the elements which were
            // already present in the queue before the start of this loop will be traversed for now
            for (int i = 0; i < sizeOfQueue; ++i) {
                // Remove the first word from the queue
                char [] word = Objects.requireNonNull(queue.peek()).toCharArray();
                queue.remove();
                // For every character of the word
                for (int pos = 0; pos < wordLength; ++pos) {
                    // Retain the original character at the current position
                    char orig_char = word[pos];
                    // Replace the current character with every possible lowercase alphabet
                    for (char c = 'a'; c <= 'z'; ++c) {
                        word[pos] = c;
                        // If the new word is equal to the target word
                        if (String.valueOf(word).equals(target)) {
                            System.out.print(String.valueOf(word)+" last word ");
                            return level + 1;
                        }
                        // Remove the word from the set if it is found in it
                        if (!D.contains(String.valueOf(word))) continue;
                        D.remove(String.valueOf(word));
                        // And push the newly generated word which will be a part of the chain
                        queue.add(String.valueOf(word));
                        System.out.print(String.valueOf(word)+",");
                    }
                    // Restore the original character at the current position
                    word[pos] = orig_char;
                }
            }
        }
        return 0;
    }
}
