package com.java.practice;

import java.util.ArrayList;
import java.util.List;

public class OracleInterview {
    // find the longest consecutive sequence in an unsorted array of integers.
    static void main() {
        int[] array = {1, 2, 3, 5, 6, 7, 9, 10, 11, 12, 14, 16, 17, 18};
        int start = 0;
        int max = 1;
        int lastIndex = 0;
        int firstIndex = 0;
        for (int i = 1; i < array.length; i++) {
            if (array[i] == array[i - 1] + 1) {
                if (max < i - start + 1) {
                    max = i - start + 1;
                    lastIndex = i;
                    firstIndex = start;
                }
            } else start = i;
        }
        System.out.println("abc " + max);
        System.out.println("abc " + firstIndex + "  " + lastIndex);

        for (int i = firstIndex; i <= lastIndex; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
        compare();
    }

    static void compare() {
        List<Integer> l = new ArrayList<>();
        long times = System.currentTimeMillis();
        for(int i = 0; i < 100000; i++){
            l.add(i);
        }
        long times2 = System.currentTimeMillis();
        System.out.println(l.getFirst()+" "+(times2-times));

        List<Integer> l2 = new ArrayList<>(100000);
        long times3 = System.currentTimeMillis();
        for(int i = 0; i < 100000; i++){
            l2.add(i);
        }
        long times4 = System.currentTimeMillis();
        System.out.println(l2.getFirst()+" "+(times4-times3));
    }
    /*
    inorder traversal to check if BST
    private boolean inorderTraverse(BinaryTree root){
        if(root==null) return false;
        inorderTraverse(root.left);
        if(min<=root.data){
            min=root.data;
        }else{
            return false ;
        }
        inorderTraverse(root.right);
        return true;
    }
    */
}
