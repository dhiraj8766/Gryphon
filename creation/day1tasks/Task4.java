package com.creation.day1tasks;

import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();

        if(marks >= 90){
            System.out.println("A Grade");
        }else if(marks >= 75){
            System.out.println("B Grade");
        }else if(marks >= 50){
            System.out.println("C Grade");
        }
        else{
            System.out.println("Fail");
        }
    }
}
