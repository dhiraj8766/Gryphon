package com.creation.day1tasks;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number");
        int numb = sc.nextInt();
        int temp=0;
        for(int i=0; i<=numb;i++){
            temp+=i;
        }
        System.out.println("sum"+temp);
    }
}
