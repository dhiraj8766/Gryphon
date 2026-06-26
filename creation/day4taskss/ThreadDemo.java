package com.creation.day4taskss;


class BoilWater extends Thread {
    public void run() {
        System.out.println("Boiling water");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Water is ready");
    }
}

class BoilMilker extends Thread {
    public void run() {
        System.out.println("Boiling milk");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Milk is ready");
    }
}

class GrindCoffee extends Thread {
    public void run() {
        System.out.println("Grinding coffee beans...");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Coffee powder is ready");
    }
}

class CoffeeMachine extends Thread {
    void show(){
        BoilWater water = new BoilWater();
        BoilMilker milker = new BoilMilker();
        GrindCoffee coffee = new GrindCoffee();
        water.start();


        try {
            water.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        milker.start();

        try {
            milker.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        coffee.start();
        try {
            coffee.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void run(){
        System.out.println("Coffee is Making");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("yessss...! Coffee is ready..........");
    }

}



public class ThreadDemo {

    public static void main(String[] args) {
        CoffeeMachine coffeeMachine = new CoffeeMachine();
        coffeeMachine.show();
        coffeeMachine.start();

        try {
            coffeeMachine.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
