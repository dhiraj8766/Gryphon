package com.creation.day3tasks;

class AreaCalculator{
    void area(int side){
        System.out.println("Area of rectangle: "+side*side);
    }

    void area(int length, int breadth){
        System.out.println("Area of rectangle: "+length*breadth);
    }
}


public class Task003 {
    public static void main(String[] args) {
        AreaCalculator areaCalculator = new AreaCalculator();
        areaCalculator.area(5);
        areaCalculator.area(5, 6);
    }
}
