package com.java.practice.priority_queue;

import java.util.PriorityQueue;

public class PriorityQueUeExample {
    static void main() {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(6);
        pq.add(1);
        pq.add(5);
        pq.add(3);
        pq.add(2);
        pq.add(4);
        System.out.println(pq);
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}
