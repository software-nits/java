package com.java.practice.interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MaximizeNumberOfNonOverlappingTasks {
    static void main() {
        int[] start = {1, 3, 0, 5, 8, 5};
        int[] end = {2, 4, 11, 7, 19, 9};
        int first = start[0];
        int second = start[0];
        for (int i : start) {
            if(i>first){
                second=first;
                first=i;
            }else if(i>second){
                second=i;
            }
        }
        System.out.println(first+" "+second);

        int [][] array = new int[start.length][2];
        for (int i = 0; i < start.length; i++) {
            array[i][0] = start[i];
            array[i][1] = end[i];
        }
        Arrays.sort(array, Comparator.comparingInt(a -> a[1]));
        System.out.println(array[0][0] + " " + array[0][1]);
        for (int i = 1; i < array.length; i++) {
            if(array[i][0] > array[i-1][1]) {System.out.println(array[i][0] + " " + array[i][1]);}
        }
    }
}
