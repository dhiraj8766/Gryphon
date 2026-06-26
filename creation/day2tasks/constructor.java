package com.creation.day2tasks;

public class constructor {

    constructor(){
        System.out.println("hello in contructor");
    }

    constructor(int a,int b){
        int c=a+b;
        System.out.println("hello in contructor2 "+c);
    }
    constructor(String a){
        System.out.println("hello in contructor3 "+a);
    }
    public static void main(String[] args) {
        constructor obj = new constructor();
        constructor obj1 = new constructor(14,34);
        constructor obj2 = new constructor("Dhiraj");

    }
}
