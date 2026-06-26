package com.creation.day3tasks;

import java.util.Scanner;

class Employee{
    private String EmployeeID;
    private String EmployeeName;
    private int Salary;

    public Employee(){

    }

    public Employee(String employeeID, String employeeName, int salary) {
        EmployeeID = employeeID;
        EmployeeName = employeeName;
        Salary = salary;
    }

    public String getEmployeeID() {
        return EmployeeID;
    }

    public void setEmployeeID(String employeeID) {
        EmployeeID = employeeID;
    }

    public String getEmployeeName() {
        return EmployeeName;
    }

    public void setEmployeeName(String employeeName) {
        EmployeeName = employeeName;
    }

    public int getSalary() {
        return Salary;
    }

    public void setSalary(int salary) {
        Salary = salary;
    }


}




public class task001 {
    public static void main(String[] args) {
        Employee em = new Employee();

        Scanner sc = new Scanner(System.in);
        String id = sc.nextLine();
        String name = sc.nextLine();
        int salary = sc.nextInt();

        em.setEmployeeID(id);
        em.setEmployeeName(name);
        em.setSalary(salary);

        System.out.println("Employee Name:"+ em.getEmployeeName());
        System.out.println("Employee ID:"+ em.getEmployeeID());
        System.out.println("Salary:"+ em.getSalary());
    }
}
