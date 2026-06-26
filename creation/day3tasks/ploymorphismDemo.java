package com.creation.day3tasks;



class Calculator{
    public void add(int a,int b){
        System.out.println(a+b);
    }

    public void add(int a,int b,int c){
        System.out.println(a+b+c);
    }
}


public class ploymorphismDemo {
    public static void main(String[] args) {
        Calculator c=new Calculator();
        c.add(1,2,3);
        c.add(1,2);
    }
}
