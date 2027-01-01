package com.java.practice.leetcode;

import java.util.ArrayList;
import java.util.List;

public class HappyNumber {
    public static void main(String[] args) {
        System.out.println(isHappy(19));
    }
    public static boolean isHappy(int n) {
        List<Integer> list = new ArrayList<>();
        list.add(n);
        return getSum(n,list);
    }
    public static boolean getSum(int num, List<Integer> list){
        int sum=0;
        while(num>0){
            sum = sum + (num%10)*(num%10);
            num=num/10;
        }
        if(sum==1) return true;
        else if(list.contains(sum)) return false;
        else {
            list.add(sum);
            return getSum(sum,list);
        }
    }
}
