package com.creation.day3tasks;


interface ATM2{
    public void withdraw();
}

class axis implements ATM2{
    public void withdraw(){
        System.out.println("Money withdraw successfully");
    }
}

public class interfaceDemo {
    public static void main(String[] args) {
        ATM2 a = new axis();
        a.withdraw();
    }
}
