package com.java.practice.merge;

import java.util.Arrays;

public class MergeTwoSortedArray {
    static void main() {
//        int[] n1 = new int[]{1, 5, 8, 11, 13, 17, 19, 23, 29};
//        int[] n2 = new int[]{3, 5, 7, 10, 15, 25, 28};
        int[] n1 = new int[]{1, 2};
        int[] n2 = new int[]{3, 4};
        int [] output = mergeArray(n1,n2);
        System.out.println(Arrays.toString(output));
    }

    private static int [] mergeArray(int[] n1, int[] n2) {
        int length = n1.length+n2.length;
        int med = length/2;
        int m1=0,m2=0;
        int [] output = new int[length];
        int i,j,k=0;
        for(i=0,j=0;i<n1.length && j<n2.length;){
            if(n1[i]<n2[j]) {
                if(k==med) m1=n1[i];
                if(k==med-1) m2=n1[i];
                output[k++]=n1[i++];
            } else {
                if(k==med) m1=n2[j];
                if(k==med-1) m2=n2[j];
                output[k++]=n2[j++];
            }
        }
        for(int n=i;n<n1.length;n++) {
            if(k==med) m1=n1[n];
            if(k==med-1) m2=n1[n];
            output[k++]=n1[n];
        }
        for(int n=j;n<n2.length;n++) {
            if(k==med) m1=n2[n];
            if(k==med-1) m2=n2[n];
            output[k++]=n2[n];
        }
        if(length%2!=0) System.out.println("median is: "+m1);
        if(length%2==0) System.out.println("median of two numbers "+m1+" and "+m2+ " is: "+ (double)(m1+m2)/2);
        return output;
    }
}
