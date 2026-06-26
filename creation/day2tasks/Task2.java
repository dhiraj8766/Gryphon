package com.creation.day2tasks;

public class Task2 {
    Task2(String name, int age, String branch){
        System.out.println("Student name: "+name);
        System.out.println("Student age: "+age);
        System.out.println("Student Branch: "+ branch);
    }

    public static void main(String[] args) {
        Task2 obj = new Task2("Dhiraj",18,"CSE");
        Task2 obj1 = new Task2("Kunal",22,"IT");
        Task2 obj2 = new Task2("Krishna",21,"ETC");
    }
}
