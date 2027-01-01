package com.java.practice.leetcode;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        int result = maxArea1(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7});
        System.out.println(result);
    }
    public static int maxArea(int[] height) {
        int result = 0;
        int left = 0;
        int right = height.length-1;
        while(left<right){
            int min = Math.min(height[left], height[right]);
            result = Math.max(result, min*(right-left));
            if(height[left]>height[right]){
                while(left<right && min>=height[--right]);
            }else{
                while(left<right && min>=height[++left]);
            }
        }
        return result;
    }
    public static int maxArea1(int[] height) {
        int result = 0;
        int left = 0;
        int right = height.length-1;
        while(left<right){
            int min = Math.min(height[left], height[right]);
            result = Math.max(result, min*(right-left));

            if(height[left]>height[right]){
                --right;
            }else{
                ++left;
            }
        }
        return result;
    }
}
