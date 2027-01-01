package com.java.practice.leetcode;

public class FindMedianOfTwoSortedArrays {
    public static void main(String[] args) {
        int [] nums1 = {1,3};
        int [] nums2 = {2,8};
//        int [] nums1 = {1,2};
//        int [] nums2 = {3,4};
        System.out.println(findMedianSortedArrays(nums1, nums2));
    }

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int length = nums1.length+nums2.length;
        int i,j;
        int m1=0;
        int m2=0;
        int k=0;
        for(i=0,j=0;i<nums1.length&&j<nums2.length;){
            if(nums1[i]<nums2[j]) {
                if(k+1==length/2) m1=nums1[i];
                if(k++==length/2) m2=nums1[i++];
            }else {
                if(k+1==length/2) m1=nums2[j];
                if(k++==length/2) m2=nums2[j++];
            }
        }
        for(int m=i;m<nums1.length;m++) {
            if(k+1==length/2) m1=nums1[m];
            if(k++==length/2) m2=nums1[m];
        }

        for(int m=j;m<nums2.length;m++) {
            if(k+1==length/2) m1=nums2[m];
            if(k++==length/2) m2=nums2[m];
        }
        System.out.println(m1+" "+m2);
        if(length%2==0){
            return (double)(m1+m2)/2;
        }else return m2;
    }
}
