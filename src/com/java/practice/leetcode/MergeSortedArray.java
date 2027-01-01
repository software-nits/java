package com.java.practice.leetcode;

public class MergeSortedArray {
    static void main() {
        int [] array1 = {1,5,8,12,23,34};
        int [] array2 = {3,4,9,11,20,38,55};
        int [] array3 = new int[array2.length+array1.length];

        int i;
        int j;
        int k=0;

        for(i=0,j=0;i<array1.length && j<array2.length;){
            if(array1[i]<array2[j]) array3[k++]=array1[i++];
            else array3[k++]=array2[j++];
        }
        while (i<array1.length) array3[k++]=array1[i++];
        while (j<array2.length) array3[k++]=array2[j++];

        for (int num: array3) System.out.print(num+", ");
    }
}
