package com.creation.day4taskss;


import java.util.LinkedList;

class MobileBrand{
    void show(){
        LinkedList<String> mobileBrand = new LinkedList<String>();

        mobileBrand.add("Oppo");
        mobileBrand.add("Vivo");
        mobileBrand.add("I-phone");
        mobileBrand.add("Samsung");

        
    }
}

public class Task004 {
    public static void main(String[] args) {
        MobileBrand mobileBrand = new MobileBrand();
        mobileBrand.show();
    }
}
