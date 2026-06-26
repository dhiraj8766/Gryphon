package com.creation.day3tasks;


abstract class Appliance{
    abstract void start();
}
class WashingMachine extends Appliance{
    void start(){
        System.out.println("Washing machine started");
    }

}

public class Task006 {
    public static void main(String[] args) {
        Appliance app = new WashingMachine();
        app.start();
    }
}
