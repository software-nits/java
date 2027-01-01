package com.java.practice.leetcode;

import java.util.Stack;

public class BasicCalculator {
    public static void main(String[] args) {
        String s = "(1+(4+5+2)-3)+(6+8)";
        System.out.println(calculate1(s));
    }
    public static int calculate1(String s) {
        Stack<Integer> stack = new Stack<>();
        int result = 0;
        int number = 0;
        int sign = 1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                // Form the number (handling multi-digit numbers)
                number = number * 10 + (c - '0');
            } else if (c == '+') {
                // Add the previous number to the result with the current sign
                result += sign * number;
                // Reset the number and set the sign to positive
                number = 0;
                sign = 1;
            } else if (c == '-') {
                // Add the previous number to the result with the current sign
                result += sign * number;
                // Reset the number and set the sign to negative
                number = 0;
                sign = -1;
            } else if (c == '(') {
                // Push the current result and sign onto the stack
                stack.push(result);
                stack.push(sign);
                // Reset the result and sign for the new sub-expression
                result = 0;
                sign = 1;
            } else if (c == ')') {
                // Add the last number to the result with the current sign
                result += sign * number;
                // Reset the number
                number = 0;
                // Pop the sign and result from the stack and combine with the current result
                result *= stack.pop(); // sign
                result += stack.pop(); // previous result
            }
        }

        // Add the last number to the result
        result += sign * number;

        return result;
    }
    public static int calculate(String s) {
        Stack<Character> stack = new Stack<>();
        int output=0;
        for(char ch:s.toCharArray()){
            if(ch==' ') continue;
            if(ch==')'){
                int operand1=0;
                while(stack.peek()!='('){

                }
            }else stack.add(ch);

        }
        return output;
    }
}
