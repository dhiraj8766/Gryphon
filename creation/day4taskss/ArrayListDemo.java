package com.creation.day4taskss;

import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> Student = new ArrayList<String>();

        Student.add("A");
        Student.add("B");
        Student.add("C");
        Student.add("D");
        System.out.println(Student);

        for (int i = 0; i < Student.size(); i++) {
            System.out.println(Student.get(i));
        }
    }
}
