package com.creation.day4taskss;

import java.util.Stack;

public class Stackdemo {
    public static void main(String[] args) {
        Stack<String> Books = new Stack<String>();

        Books.push("Java");
        Books.push("Python");
        Books.push("PHP");
        Books.push("JavaScript");

        System.out.println("Books in Stack: "+Books);

        System.out.println("Toop Books in Stack: "+Books.peek());

        System.out.println("Remove Books in Stack: "+Books.pop());
        System.out.println("Remove Books in Stack: "+Books.pop());

        System.out.println("Remaining Books in Stack: "+Books);

    }
}
