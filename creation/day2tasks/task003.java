package com.creation.day2tasks;


class Animal{
    Animal(){
        System.out.println("Animal created");
    }
}

class Dog extends Animal{
    Dog(){
        System.out.println("Dog created");
    }
}

public class task003 extends Dog{
    public static void main(String[] args) {
        Dog obj = new Dog();
    }
}
