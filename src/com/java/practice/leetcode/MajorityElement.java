package com.java.practice.leetcode;

public class MajorityElement {
    static void main() {
        int [] array = {1,2,3,2,2,7,2,2};
        int majority = array[0];
        int count = 0;
        for (int value : array) {
            if (count == 0) majority = value;
            if (value == majority) count++;
            else count--;
        }
        count=0;
        for(int value: array) if(value==majority) count++;
        if(count>array.length/2) System.out.println(majority);
        else System.out.println("Not found.");
    }
}
