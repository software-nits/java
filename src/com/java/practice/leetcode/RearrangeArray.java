package com.java.practice.leetcode;

public class RearrangeArray {
    public static void main(String[] args) {
        int [] array = {-1,-1,6,1,9,3,2,-1,4,-1};

        for(int i=0;i<array.length;i++){
            if(array[i]!=-1){
                int temp = array[i];
                if (i != temp) {
                    array[i--]=array[temp];
                    array[temp]=temp;
                }
            }
        }
        for (int num:array) System.out.print(num+" ");
    }
}
