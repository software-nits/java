package com.java.practice.codingninjas;

public class EntireSortedMatrixSearch {
    public static void main(String[] args) {
        int [][] array = {  {3,5,7,8,10},
                            {12,13,15,16,19},
                            {20,22,24,26,30},
                            {32,35,38,39,45}
                            };
        int target =27;
        int start=0,end=array.length*(array[0].length-1);
        while (start<=end){
            int mid = (end+start)/2;
            int row=mid/array[0].length;
            int column=mid%array[0].length;
            if(array[row][column]==target){
                System.out.println(row+", "+column+" "+array[row][column]);
                return;
            }else if(array[row][column]<target) start=mid+1;
            else end=mid-1;
        }
        System.out.println("not found");
    }
}
