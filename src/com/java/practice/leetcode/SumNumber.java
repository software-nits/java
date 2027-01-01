package com.java.practice.leetcode;

public class SumNumber {
    public static void main(String[] args) {

    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int n1 = l1.val;
        int n2 = l2.val;
        ListNode result = new ListNode();
        int carry =0;
        while(l1.next!=null && l2.next!=null){
            int temp = l1.val+l2.val+carry;
            carry = temp/10;
            result.val = temp %10;
            result.next = new ListNode();
            result = result.next;
            l1=l1.next;
            l2=l2.next;
        }
        while(l1.next!=null){
            int temp = l1.val+carry;
            carry = temp/10;
            result.val = temp %10;
            result.next = new ListNode();
            result = result.next;
            l1=l1.next;
        }
        while(l2.next!=null){
            int temp = l2.val+carry;
            carry = temp/10;
            result.val = temp %10;
            result.next = new ListNode();
            result = result.next;
            l2=l2.next;
        }
        if(carry>0){
            result.val= carry;
        }
        return result;
    }
    public static class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
}
