package com.creation.day2tasks;


class Employee{
    String employeeName;
    int salary;
    Employee(String employeeName, int salary){
        this.employeeName = employeeName;
        this.salary = salary;
        System.out.println(employeeName);
        System.out.println(salary);
    }
}

class Manager extends Employee{


    Manager(String employeeName, int salary, String department) {

        super(employeeName, salary);
        System.out.println(department);
    }
}


public class task004 {
    public static void main(String[] args) {
        Manager obj = new Manager("Dhiraj",300000,"DS");
    }

}
