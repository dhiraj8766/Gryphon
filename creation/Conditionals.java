package com.creation;

import java.util.Scanner;

public class Conditionals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();
        if(age>=18){
            System.out.println("Eligible for license");
        }else {
            System.out.println("Not Eligible for license");
        }

        for(int i=0; i<=age; i++){
            System.out.println("for"+i);
        }
        int i=1;

        while(i<=age){
            System.out.println("while::"+i);
            i++;
        }
    }
}
