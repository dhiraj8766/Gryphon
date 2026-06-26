package com.creation.day2tasks;

class parent2{
    public void car(){
        System.out.println("Audi");
    }
    public void house(){
        System.out.println("3bhk");
    }
}


class Sister extends parent2{
    public void vehicle(){
        System.out.println("OLA");
    }
}

class Brother extends parent2{
    public void vehicle(){
        System.out.println("R15");
    }
}

public class Hierarchical {
    public static void main(String[] args) {
        Sister s=new Sister();
        Brother b=new Brother();

        s.house();
        b.car();
        b.vehicle();
        s.vehicle();
        b.house();
        s.car();
    }
}
