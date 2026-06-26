package com.creation.day2tasks;

import java.util.Scanner;

public class Task3 {

    public void checkEvenOdd(int num){

        if(num==0){
            System.out.println("number is 0");
        }
        else if(num%2==0){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        Task3 obj=new Task3();
        obj.checkEvenOdd(a);
    }
}
