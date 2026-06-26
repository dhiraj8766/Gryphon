package com.creation.day2tasks;

public class Task4 {

    Task4(){
        System.out.println("Hello Employee");
    }
    Task4(String EmployeeName){
        System.out.println("Hello "+EmployeeName);
    }
    Task4(String EmployeeName, int salary){
        System.out.println("Hello "+EmployeeName+"Salary: "+salary);
    }

    public static void main(String[] args) {
        Task4 obj4 = new Task4();
        Task4 obj2 = new Task4("Kunal");
        Task4 obj3 = new Task4("Kunal",17);
    }
}
