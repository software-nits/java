package com.java.practice.leetcode;

public class MaximumAfterFlip {
    public static void main(String[] args) {
        int [] array = {1,0,1,0,1,0,1,0,1,0,1,1,0,0,1,1};
        int flip = 0;
        System.out.println(longestOnes(array, flip));
        int max=0;
        int sum=0;
        int i;
        int start =0;

        for (i=0;i<array.length;i++){
            if(array[i]==1) {
                sum++;
            }
            else if(flip>0){
                sum++;
                flip--;
            }else {

                for(int k=start;k<i;k++){
                    if(array[k]==1)start++;
                    else {
                        start++;
                        i--;
                        flip++;
                        sum=i-start+1;
                        break;
                    }
                }
            }
            max=Math.max(sum,max);
        }
        System.out.println(max);
    }
    public static int longestOnes(int[] nums, int k) {
        int ans=0;
        int i=0;
        int j=0;
        int flip =0;
        while(i<nums.length){
            if(nums[i]==0) flip++;
            while(flip>k){
                if(nums[j]==0) flip--;
                j++;
            }
            ans = Math.max(ans, i-j+1);
            i++;
        }
        return ans;
    }
}
