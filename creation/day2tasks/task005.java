package com.creation.day2tasks;


class Shape{
    Shape(){
        System.out.println("Shape constructor");
    }
}
class Rectangle extends Shape{
    Rectangle(){
        System.out.println("Rectangle constructor");
    }
}


public class task005 {
    public static void main(String[] args) {
        Rectangle obj = new Rectangle();
    }
}
