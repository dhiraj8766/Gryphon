package com.creation.day2tasks;

class person{

    person(){
        System.out.println("dhiraj");
    }
}

class student2 extends person{
    student2(){

        System.out.println("cse");
    }

}
public class itask1 extends student2{
    public static void main(String[] args) {
        student2 obj = new student2();
    }

}
