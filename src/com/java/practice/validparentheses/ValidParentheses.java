package com.java.practice.validparentheses;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/**
 * Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.
 * <p>
 * An input string is valid if:
 * <p>
 * Open brackets must be closed by the same type of brackets.
 * Open brackets must be closed in the correct order.
 * Every close bracket has a corresponding open bracket of the same type.
 */
public class ValidParentheses {
    public static void main(String[] args) {
        String pattern = "{}[{}]";
        System.out.println(checkValidParenthesesWitStack(pattern));
    }

    private static boolean checkValidParenthesesWitStack(String pattern) {
        Stack<Character> stack = new Stack<>();
        Map<Character,Character> map = new HashMap<>();
        map.put(')','(');
        map.put('}','{');
        map.put(']','[');
        for(int i=0;i<pattern.length();i++){
            if(map.containsValue(pattern.charAt(i))) stack.add(pattern.charAt(i));
            else if(map.containsKey(pattern.charAt(i))) {
                if (stack.empty()) return false;
                else if (stack.pop() != map.get(pattern.charAt(i))) return false;
            }
        }
        return stack.empty();
    }
    private static boolean checkValidParentheses(String pattern) {
        StringBuilder str = new StringBuilder(pattern);
        while (str.indexOf("()") > -1 || str.indexOf("{}") > -1 || str.indexOf("[]") > -1) {
            if(str.indexOf("()") > -1) str.replace(str.indexOf("()"), str.indexOf("()") + 2, "");
            if(str.indexOf("{}") > -1) str.replace(str.indexOf("{}"), str.indexOf("{}") + 2, "");
            if(str.indexOf("[]") > -1) str.replace(str.indexOf("[]"), str.indexOf("[]") + 2, "");
        }
        return str.length() == 0;
    }
}
