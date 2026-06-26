package com.creation.day4taskss;

import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> Student = new LinkedList<String>();
        Student.add("Katru");
        Student.add("Khandu");
        Student.add("Donu");

        System.out.println(Student);
        for(String s: Student){
            System.out.println(s);
        }
    }
}
