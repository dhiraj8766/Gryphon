package com.creation.day2tasks;

import java.util.Scanner;

public class Task1 {

    public int square(int a){
        int b=a*a;

        return b;
    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        Task1 t1=new Task1();
        System.out.println("square "+t1.square(a));
    }
}
