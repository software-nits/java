package com.java.practice.leetcode;

public class Median {
    static void main() {
        int [] nums1 = {1,2};
        int [] nums2 = {3,4};
        findMedianSortedArrays(nums1,nums2);
    }
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int m=0,m1=0,m2=0;
        int i,j;
        for(i =0,j=0;i<nums1.length&&j<nums2.length;){
            if(nums1[i]<nums2[j]){
                if(m+1==(nums1.length+nums2.length)/2) m1 = nums1[i];
                if(m==(nums1.length+nums2.length)/2) m2 = nums1[i];
                i++;
            }else {
                if(m+1==(nums1.length+nums2.length)/2) m1 = nums2[j];
                if(m==(nums1.length+nums2.length)/2) m2 = nums2[j];
                System.out.println("j "+nums2[j]);
                j++;

            }
            m++;
        }
        for(int k=i;k<nums1.length;k++){

            if(m+1==(nums1.length+nums2.length)/2) m1 = nums1[k];
            if(m==(nums1.length+nums2.length)/2) m2 = nums1[k];
            m++;
        }
        for(int k=j;k<nums2.length;k++){
            if(m+1==(nums1.length+nums2.length)/2) m1 = nums2[k];
            if(m==(nums1.length+nums2.length)/2) m2 = nums2[k];
            m++;
        }
        System.out.println("m1 : "+m1+" m2 : "+m2);
        if((nums1.length+nums2.length)%2==0) return (m1+m2)/2;
        else return m2;
    }
}
