package com.creation.day3tasks;



class Student{
    private String name;
    private String rollNo;
    private String Course;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getCourse() {
        return Course;
    }

    public void setCourse(String course) {
        Course = course;
    }
}




public class Task007 {

    public static void main(String[] args) {
        Student s=new Student();
        s.setName("John");
        s.setRollNo("12345");
        s.setCourse("Java");


        System.out.println("Name: "+s.getName()
        +"\nRoll No: "+s.getRollNo()
        +"\nCourse: "+s.getCourse());
    }
}
