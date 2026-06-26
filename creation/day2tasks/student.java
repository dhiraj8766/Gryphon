package com.creation.day2tasks;

public class student {

    student(){
        System.out.println("Hello im student");
    }

    student(String name){
        System.out.println("Hello "+name);
    }

    student(int a){
        System.out.println("age: "+a);
    }

    public static void main(String[] args) {
        student a=new student();
        student b=new student("Dhiraj");
        student c=new student(21);

    }
}
