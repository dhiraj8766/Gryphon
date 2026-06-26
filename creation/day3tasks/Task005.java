package com.creation.day3tasks;


abstract class Payment{
    abstract void pay();
}

class UPIPayment extends Payment{
    public void pay(){
        System.out.println("Payment successful");
    }
}


public class Task005 {
    public static void main(String[] args) {
        Payment pay = new UPIPayment();
        pay.pay();
    }
}
