package com.java.practice.leetcode;

import java.util.ArrayList;
import java.util.List;

public class LongestIncreasingSubsequence {
    public static void main(String[] args) {
        int [] array = {1,4,8,14,15,6,-1,19};
//        int [] array = {0,1,0,3,2,3};
//        int [] array = {9,1,9,1};
//        int [] array = {10,9,2,5,3,7,101,18};
        List<Integer> list = new ArrayList<>();
//        for (int num : array) {
//            int index = getIndex(list, num);
//            if (index == list.size()) list.add(num);
//            else list.set(index, num);
//        }
        for (int num : array) {
            if(list.isEmpty()){
                list.add(num);
                continue;
            }
            if(num >list.get(list.size()-1)) {
                list.add(num);
                continue;
            }
            if(num <=list.get(0)) {
                list.set(0, num);
                continue;
            }
            int index = getIndex(list, num);
            if(num <=list.get(0)) {
                list.set(index, num);
                continue;
            }
            if (index == list.size()) list.add(num);
            else list.set(index, num);
        }
        System.out.println(list.size());
        System.out.println(array.length);
        System.out.println(list);
    }

    private static int getIndex(List<Integer> list, int num) {
        int low=0;
        int high=list.size();
        while(low<high){
            int mid = (low+high)/2;
            if(num == list.get(mid)) return mid;
            if(num > list.get(mid) && num < list.get(mid+1)) return mid+1;
            if(num < list.get(mid) && num > list.get(mid-1)) return mid;
            if(list.get(mid)<num) low=mid+1;
            else high = mid-1;
            if(low==high) return mid;
        }
        return 0;

    }
}
