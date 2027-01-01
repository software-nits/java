package com.java.practice;

public class SortZeroAndOnes {
    static void main() {
        int [] array = {0,0,1,1,1,0};
//        0 1 1 0 1
        int p1=0;
        for(int i=p1+1;i<array.length && p1<array.length;i++){
            if(array[i]==0){
                int temp =array[p1];
                array[p1++]=array[i];
                array[i]=temp;
            }
        }
        for (int i=0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
    }
}
