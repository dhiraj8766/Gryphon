package com.creation.day3tasks;


class Employee2{
    void work(){
        System.out.println("Employee working");
    }
}
class Developer2 extends Employee2{
    void work(){
        System.out.println("Developer working");
    }
    void callEmployeeWork(){
        super.work();
    }
}

public class Task004 {
    public static void main(String[] args) {
        Developer2 d=new Developer2();
        d.work();
        d.callEmployeeWork();
    }
}
