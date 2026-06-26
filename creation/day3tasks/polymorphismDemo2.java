package com.creation.day3tasks;

class Women{
    public void work(){
        System.out.println("Women is working!");
    }

    public void showWomen(){
        System.out.println("Women");
    }
}

class Teacher extends Women{
    public void work(){
        System.out.println("Teacher is working!");
    }

    public void showTeacher(){
        System.out.println("Teacher");
    }

    public void callWomenWork(){
        super.work();
    }

}

public class polymorphismDemo2 {
    public static void main(String[] args) {
        Teacher t=new Teacher();
        //work
        t.work();
        t.callWomenWork();

        //Showing
        t.showWomen();
        t.showTeacher();


    }
}
