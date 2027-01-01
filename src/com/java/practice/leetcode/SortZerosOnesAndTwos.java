package com.java.practice.leetcode;

public class SortZerosOnesAndTwos {
    static void main() {
        int [] array = {1,2,1,0,2,0,2,0,0,1,2,1,1,2};   // 0,0,0,1,1,0,1,2,0,1,2,2,2
        int high=array.length-1;
        int low=0;
        int mid=0;
        while(mid<=high){
            if(array[mid]==0){
                swap(low,mid,array);
                low++;
                mid++;
            } else if(array[mid]==1){
                mid++;
            }else {
                swap(high,mid,array);
                high--;
            }
        }
        for (int num: array)System.out.print(num+", ");
    }

    private static void swap(int low, int mid, int[] array) {
        int temp=array[low];
        array[low]=array[mid];
        array[mid]=temp;
    }
}
