package com.creation.day4taskss;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<String>();

        queue.add("Rahul");
        queue.add("Daniel");
        queue.add("Nilesh");

        System.out.println(queue);

        for(String s: queue){
            System.out.println(s);
        }
    }

}
