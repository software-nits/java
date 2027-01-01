package com.java.practice.interview;

public class SortedMatrixSearch {
    static void main() {
        int [][] array = {  {3,8,18,25,30},
                            {5,10,21,28,32},
                            {9,12,24,31,35},
                            {11,15,27,33,38},
                            {13,16,34,39,45}
                            };
        int k =20;
        int i=0,j=array[0].length-1;
        while (i<array.length && j>=0){
            if(array[i][j]==k){
                System.out.println(i+", "+j+" "+array[i][j]);
                return;
            }else if(array[i][j]<k) i++;
            else j--;
        }
        System.out.println("not found");
    }
}
