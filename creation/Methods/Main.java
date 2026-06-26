package com.creation.Methods;

import java.util.Scanner;

public class Main {

    public void add(int a, int b) {
        System.out.println(a + b);
    }
    public void multiply(int a, int b) {
        System.out.println(a * b);
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        int a = sc.nextInt();
        System.out.println("Enter the second number");
        int b = sc.nextInt();

        Main m = new Main();
        m.add(a, b);
        m.multiply(a, b);
    }
}
