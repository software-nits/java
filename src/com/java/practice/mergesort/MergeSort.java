package com.java.practice.mergesort;

public class MergeSort {
    public static void main(String[] args) {
        int [] array = {3,9,12,13,4,11,5,7,18};
        int [] result = mergeSort(array, 0,array.length);
    }

    private static int[] mergeSort(int[] array, int low, int high) {
        int mid = low + (high-low)/2;
        if(low<high){
            mergeSort(array,low,mid);
            mergeSort(array,mid+1,high);
            sort(array,low,mid,high);
        }
        return array;
    }

    private static void sort(int[] array, int low, int mid, int high) {
        int [] tempArray = new int[high-low+1];
        for(int i=0;i<tempArray.length;i++){
//            if()
        }

    }
}
