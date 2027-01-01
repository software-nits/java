package com.java.practice.leetcode.binary_search;

public class SingleElement {
    static void main() {
        int[] array = {1,1,2,2,3,4,4,8,8};
        System.out.println(singleNonDuplicate(array));
    }

    private static int singleNonDuplicate(int[] array) {

        if(array.length==1) return array[0];
        if(array[0]!=array[1]) return array[0];
        if(array[array.length-1]!=array[array.length-2]) return array[array.length-1];
        int left=1;
        int right = array.length-2;
        while (left<=right){
            int mid = (left+right)/2;
            if(array[mid]!=array[mid-1] && array[mid]!=array[mid+1]) return array [mid];
            if(mid%2==0){
                if(array[mid]==array[mid+1]) left=mid+1;
                else right = mid-1;
            }else {
                if(array[mid]==array[mid-1]) left=mid+1;
                else right = mid-1;
            }
        }
        return -1;
    }
}
