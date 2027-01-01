package com.java.practice.leetcode;

public class RemoveDuplicateFromSortedArray {
    public static void main(String[] args) {
        int [] array = {1,1,1,2,2,2,3,3,3,4,5};
        print(removeDuplicateFromSortedArray(array));
        array = new int[]{1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 5};
        print(rotateArray(array));
        array = new int[]{1, 2, 0, 0, 2, 0, 3, 3, 0, 4, 5};
        print(removeZeroFromArray(array));
    }

    public static int [] removeZeroFromArray(int[] array) {
        int next = -1;
        int i;
        for(i=0;i<array.length;i++) {
            if(array[i]==0){
                next = i+1;
                break;
            }
        }
        if(next<0) return array;
        for (int j=next;j<array.length;j++){
            if(array[j]!=0){
                array[i++]=array[j];
                array[j]=0;
            }
        }
        return array;
    }
    public static int [] rotateArray(int[] array) {
        int next = array[0];
        array[0] = array[array.length-1];
        for(int i=1;i<array.length;i++) {
            int temp = array[i];
            array[i] = next;
            next = temp;
        }
        return array;
    }

    public static int [] removeDuplicateFromSortedArray(int[] array) {
        int unique =0;//{1,1,1,2,2,2,3,3,3,4,5};
        for(int i=1;i<array.length;i++) if(array[unique]!=array[i]) array[++unique]=array[i];
        return array;
    }


    public static void print(int [] array){
        for (int num: array) System.out.print(num+" ");
        System.out.println();
        System.out.println("-------------------------------");
    }
}
