package com.java.practice.leetcode;

import java.util.Stack;

public class NextGreaterElement {
    public static void main(String[] args) {
        int [] array = {5,6,3,11,8,14,19,15,7};
        int [] NGE = new int[array.length];
        Stack<Integer> stack = new Stack<>();
        for (int i=array.length*2-1;i>=0;i--){
            while (!stack.isEmpty() && stack.peek()<= array[i%array.length]){
                stack.pop();
            }
            if(i<array.length){
                NGE[i] = stack.isEmpty() ? -1 : stack.peek();
            }
            stack.push(array[i%array.length]);
        }
        for(int n: NGE) System.out.print(n+", ");
    }
}
