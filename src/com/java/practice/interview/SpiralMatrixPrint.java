package com.java.practice.interview;

public class SpiralMatrixPrint {
    public static void main(String[] args) {
        int [][] array = {  {3,8,18,25,30},
                            {5,10,21,28,32},
                            {9,12,24,31,35}
        };
        int length = Math.min(array.length, array[0].length);
        length = length%2==0?(length/2)-1:length/2;
        for (int i=0;i<=length;i++){
            for( int j=i;j<array[0].length-i;j++) System.out.print(" "+array[i][j]);
            for( int j=i+1;j<array.length-i;j++) {
                System.out.print(" "+array[j][array[0].length-i-1]);
            }
            for( int j=array[0].length-i-2;(j>i-1);j--) {
                System.out.print(" "+array[array.length-i-1][j]);
            }
            for( int j=array.length-i-2;j>i;j--) {
                System.out.print(" "+array[j][i]);
            }
            System.out.println();
        }

    }
}
