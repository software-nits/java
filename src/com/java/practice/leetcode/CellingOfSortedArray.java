package com.java.practice.leetcode;

public class  CellingOfSortedArray {
    static void main() {
        int [] array = {1,4,5,6,9,12,15,21,23,34};
        int [] array1 = {1,4,5,5,5,12,15,21,21,34};
        int target = 10;
        System.out.println(findCelling(array,target));
        System.out.println(findFloor(array,target));
        System.out.println(search(array,target));
        int [] firstAndLast = findFirstAndLast(array1,5);
        System.out.println(firstAndLast[0]+" "+firstAndLast[1]);
    }

    private static int findCelling(int[] array, int target) {
        int start = 0;
        int end = array.length-1;
        while(start<= end){
            int mid = (start+end)/2;
            if(array[mid]==target) return array[mid];
            if(target>array[mid]) start = mid+1;
            else end = mid-1;
        }
        return array[start];
    }
    private static int findFloor(int[] array, int target) {
        int start = 0;
        int end = array.length-1;
        while(start<= end){
            int mid = (start+end)/2;
            if(array[mid]==target) return array[mid];
            if(target>array[mid]) start = mid+1;
            else end = mid-1;
        }
        return array[end];
    }
    private static int search(int[] array, int target) {
        int start = 0;
        int end = array.length-1;
        while(start<= end){
            int mid = (start+end)/2;
            if(array[mid]==target) return array[mid];
            if(target>array[mid]) start = mid+1;
            else end = mid-1;
        }
        return -1;
    }
    private static int[] findFirstAndLast(int[] array, int target) {
        return new int [] {firstOccurrence(array,target), lastOccurrence(array,target)};
    }

    private static int lastOccurrence(int[] array, int target) {
        int last=-1;
        int start = 0;
        int end = array.length-1;
        while(start<= end){
            int mid = (start+end)/2;
            if(array[mid]==target) {
                last=mid;
                start = mid+1;
            }else if(target>array[mid]) {
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return last;
    }

    private static int firstOccurrence(int[] array, int target) {
        int first=-1;
        int start = 0;
        int end = array.length-1;
        while(start<= end){
            int mid = (start+end)/2;
            if(array[mid]==target) {
                first=mid;
                end = mid-1;
            }else if(target>array[mid]) {
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return first;
    }

}
