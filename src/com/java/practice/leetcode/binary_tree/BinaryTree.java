package com.java.practice.leetcode.binary_tree;

public class BinaryTree {
    static Node root;
    static void main() {
        int [] array = {8,7,12,15,2,5};
        for (int data : array) insert(data);

        inOrderTraverse(root);
        System.out.println();
        preOrderTraverse(root);
        System.out.println();
        postOrderTraverse(root);
    }

    private static void inOrderTraverse(Node root) {
        if (root == null) return;
        inOrderTraverse(root.left);
        System.out.print(root.data + " ");
        inOrderTraverse(root.right);
    }
    private static void preOrderTraverse(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preOrderTraverse(root.left);
        preOrderTraverse(root.right);
    }
    private static void postOrderTraverse(Node root) {
        if (root == null) return;
        postOrderTraverse(root.right);
        System.out.print(root.data + " ");
        postOrderTraverse(root.left);
    }

    static void insert(int data) {
        root = insertRecord(root,data);
    }

    private static Node insertRecord(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }else if (data < root.data) {
            root.left = insertRecord(root.left, data);
        }else if (data > root.data) {
            root.right = insertRecord(root.right, data);
        }
        return root;
    }


    static class Node{
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data = data;
        }
    }
}
