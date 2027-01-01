package com.java.practice.leetcode.permutations;

import java.util.ArrayList;
import java.util.List;

public class Print {
    static void main() {
        String str = "ABCDE";
        String strDuplicate = "ABCB";
//        backTrack(new ArrayList<>(), str);
        List<List<String>> result = new ArrayList<>();
        printPermutations(result, new ArrayList<>(), str);
        result.forEach(System.out::println);
        List<List<String>> resultWithDuplicate = new ArrayList<>();
        printPermutationsWithDuplicate(resultWithDuplicate, new ArrayList<>(), strDuplicate, new boolean[str.length()]);
        resultWithDuplicate.forEach(System.out::println);
    }

    private static void backTrack(List<String> tempList, String str) {
        if (tempList.size() == str.length()) {
            System.out.println();
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            if (tempList.contains(String.valueOf(str.charAt(i)))) continue;
            tempList.add(String.valueOf(str.charAt(i)));
            System.out.print(str.charAt(i));
            backTrack(tempList, str);
            tempList.removeLast();
        }
    }
    private static void printPermutationsWithDuplicate(List<List<String>> result, List<String> tempList, String str, boolean[] used) {
        if (tempList.size() == str.length() && !result.contains(tempList)) {
            result.add(new ArrayList<>(tempList));
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            if (used[i]) continue;
            tempList.add(String.valueOf(str.charAt(i)));
            used[i] = true;
            printPermutationsWithDuplicate(result, tempList, str,used);
            tempList.removeLast();
            used[i] = false;
        }
    }
    private static void printPermutations(List<List<String>> result, List<String> tempList, String str) {
        if (tempList.size() == str.length()) {
            result.add(new ArrayList<>(tempList));
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            if (tempList.contains(String.valueOf(str.charAt(i)))) continue;
            tempList.add(String.valueOf(str.charAt(i)));
            printPermutations(result, tempList, str);
            tempList.removeLast();
        }
    }
}
