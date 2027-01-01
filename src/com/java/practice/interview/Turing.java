package com.java.practice.interview;

public class Turing {
    public static void main2(String[] args) {
        int [] array = {5, 25, 16, 9, 8, 4, 9};
        System.out.print(solution(array));
    }
    public static int solution(int[] arr) {
        int maxSum = 0;
        int sum = 0;
        int chance = 4;
        for(int i=arr.length-chance;i<arr.length;i++) sum = sum+arr[i];
        for(int i=0;i<chance;i++){
            sum = sum+arr[i]-arr[arr.length-chance+i];
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int [] array = {0,2,0,1,1,2,0,2,1};
        int left=0;
        int right=array.length;

        for (int i:array){
            if(i==0) left++;
            else break;
        }
        for(int i=left;i<right;i++){
            if(array[i]==0){
                array[left++]=0;
                array[i]=1;
            }else if(array[i]==2){
                array[i--]=array[--right];
                array[right]=2;
            }
        }
        for(int n:array) System.out.print(n+", ");
        System.out.println();
        int [] array1 = {0,2,0,1,1,2,0,2,1};
        sortColors(array1);
        for(int n:array1) System.out.print(n+", ");
    }
    public static void sortColors(int[] nums) {
        int low=0;
        int high=nums.length-1;
        int mid=0;
        while(mid<=high) {
            if(nums[mid]==0) {
                nums[mid++]=nums[low];
                nums[low++]=0;
            }else if(nums[mid]==1) {
                mid++;
            }else if(nums[mid]==2) {
                nums[mid]=nums[high];
                nums[high--]=2;
            }
        }
    }
}
