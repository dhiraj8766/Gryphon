package com.creation.day4taskss;


import java.util.LinkedList;

class LinkedListDemo2{
    void show(){
        LinkedList<String> list = new LinkedList<String>();

        list.add("Gondia junction");
        list.add("Bhopal junction");
        list.add("Badnera junction");
        list.add("Akola junction");
        list.add("Warud Junction");


        System.out.println(list);
        list.remove("Gondia junction");
        System.out.println(list);
    }

}
public class Task003 {
    public static void main(String[] args) {
        LinkedListDemo2 linkedListDemo2 = new LinkedListDemo2();
        linkedListDemo2.show();
    }
}
