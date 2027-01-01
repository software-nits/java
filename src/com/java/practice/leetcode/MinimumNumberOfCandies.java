package com.java.practice.leetcode;

import java.util.Arrays;

public class MinimumNumberOfCandies {
    public static void main(String[] args) {
        int[] array = {1,2,87,87,87,2,1};
        print(array);
        System.out.println(candy(array));
    }
    private static int candy(int[] ratings) {
        int[] candies = new int[ratings.length];
        Arrays.fill(candies, 1);
        print(candies);
        for(int i=1;i<candies.length;i++){
            if(ratings[i-1]<ratings[i]) candies[i]=candies[i-1]+1;
        }
        print(candies);
        for(int i=candies.length-2;i>=0;i--){
            if (ratings[i] > ratings[i+1]) {
                candies[i] = Math.max(candies[i], candies[i+1] + 1);
            }
        }
        print(candies);
        int candySum=0;
        for(int candy: candies) candySum = candySum + candy;
        return candySum;
    }
    private static void print(int[] array){
        for(int num: array) System.out.print(num+", ");
        System.out.println();
    }
}
