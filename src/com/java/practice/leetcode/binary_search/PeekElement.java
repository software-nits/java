package com.java.practice.leetcode.binary_search;

public class PeekElement {
    static void main() {
        int[] array = {1, 3, 20, 4, 1, 0, 5, 4};
        System.out.println(findPeek(array));
    }

    // find the peek element in the array, peek element is the element which is greater than its neighbors
    private static int findPeek(int[] array) {
        if (array == null || array.length == 0) return -1;
        if(array.length==1) return array[0];
        if(array[0]>array[1]) return array[0];
        if(array[array.length-1]>array[array.length-2]) return array[array.length-1];
        int left =1;
        int right =array.length-2;
        while(left<=right){
            int mid = (left+right)/2;
            if(array[mid-1]<array[mid] && array[mid]>array[mid+1]) return array[mid];
            else if(array[mid-1]<array[mid]) left=mid+1;
            else right = mid-1;
        }
        return -1;
    }
}
