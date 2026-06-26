package com.creation.day3tasks;



abstract class ATM{
    abstract void withdraw();

}

class HDFC extends ATM{
    void withdraw(){
        System.out.println("Money withdraw successfully!");
    }
}



public class AbstractionDemo1 {
    public static void main(String[] args) {
        ATM a=new HDFC();
        a.withdraw();
    }
}
