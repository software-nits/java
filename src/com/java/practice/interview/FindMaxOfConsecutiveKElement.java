package com.java.practice.interview;

public class FindMaxOfConsecutiveKElement {
    // Given an array of integers and a number k, find the maximum for each and every contiguous subarray of size k.
    static void main() {
        int [] arr = {1,3,-1,-3,-3,5,3,6,7};
        int k=3;

        for (int i=0; i<=arr.length-k; i++){
            int max = Integer.MIN_VALUE;
            for(int j=i; j<i+k; j++){
                max = Math.max(max, arr[j]);
            }
            System.out.print(max+" ");
        }
        int [] output = method(arr,k);
        for(int i:output) System.out.print(i+" ");
    }
    private static int[] method(int[] arr, int k) {
        int [] output = new int[arr.length-k+1];
        int max = Integer.MIN_VALUE;
        int m=0;
        for(int i=0; i<k-1; i++){max = Math.max(max, arr[i]);}
        for(int i=k-1;i<arr.length;i++){
            max = Math.max(max,arr[i]);
            output[m++]=max;
        }
        return output;
    }
}
