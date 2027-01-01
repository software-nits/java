package com.java.practice.addtwonumber;

import java.util.ArrayList;
import java.util.List;

/**
 * You are given two non-empty linked lists representing two non-negative integers. The digits are stored in reverse order, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.
 *
 * You may assume the two numbers do not contain any leading zero, except the number 0 itself.
 * Example:
 *
 * Input: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
 * Output: [8,9,9,9,0,0,0,1]
 */
public class AddTwoNumber {
    public static void main(String[] args) {
        int[] n1 = new int[]{9, 9, 9, 9, 9, 9, 9};
        int[] n2 = new int[]{9, 9, 9, 9};
        List<Integer> output = addTwoNumber(n1,n2);
        System.out.println(output);
    }

    private static List<Integer> addTwoNumber(int[] n1, int[] n2) {
        List<Integer> output = new ArrayList<>();
        int length = Math.max(n1.length, n2.length);
        int c=0;
        for(int i=0;i<length;i++){
            int d1=0,d2=0;
            if(i<n1.length) d1=n1[i];
            if(i<n2.length) d2=n2[i];
            c=d1+d2+c;
            output.add(c%10);
            c = c>9?1:0;
        }
        if(c==1) output.add(1);
        return output;
    }
}
