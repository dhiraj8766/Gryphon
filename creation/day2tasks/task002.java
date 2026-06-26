package com.creation.day2tasks;

import java.util.Scanner;

class vehicle {
    String brand;
    vehicle(String brand){
        this.brand = brand;
        System.out.println(brand);
    }
}

class Car extends vehicle {
    String model;
    Car(String brand,String model){
        super(brand);
        System.out.println(model);
    }
}

public class task002 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String brand = sc.nextLine();
        String model = sc.nextLine();
        Car car = new Car(brand, model);
    }
}
