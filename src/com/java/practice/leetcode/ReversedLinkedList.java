package com.java.practice.leetcode;

public class ReversedLinkedList {
    static void main() {
        LinkedListEx  linkedListEx = new LinkedListEx();
        linkedListEx.head = new Node(14);
        linkedListEx.head.next = new Node(54);
        linkedListEx.head.next.next = new Node(27);
        linkedListEx.head.next.next.next = new Node(19);
        linkedListEx.head.next.next.next.next = new Node(45);
        Node node = linkedListEx.reverse(linkedListEx.head);
        System.out.println(node.data);
    }

    static class  LinkedListEx{
        Node head;
        // 4->54->27->19->45
        private Node reverse(Node head){

            Node newHead = null;

            while (head != null) {
                Node temp = head.next;
                head.next = newHead;
                newHead = head;
                head = temp;
            }
            return newHead;
        }
    }


    static class Node{

        int data;
        Node next;
        Node previous;

        public Node(int data) {
            this.data = data;
        }
    }
}
