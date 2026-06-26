package com.creation;

import java.util.Scanner;

public class SCclass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Name: ");
        String name = sc.nextLine();
        System.out.println("Hello "+ name);
    }
}
