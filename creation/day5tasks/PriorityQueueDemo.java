package com.creation.day5tasks;


import java.util.PriorityQueue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(1);
        pq.add(4);
        pq.add(89);
        pq.add(58);
        pq.add(78);
        pq.add(3);
        pq.add(7);
        pq.add(9);
        pq.add(5);

        System.out.println(pq);
    }
}
