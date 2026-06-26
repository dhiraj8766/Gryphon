package com.creation.day2tasks;


class grandfather{
    public void plot(){
        System.out.println("3 Cr");
    }
}

class father extends grandfather{
    public void car(){
        System.out.println("Audi");
    }
}

class sone extends father{
    public void toy(){
        System.out.println("Sam");
    }
}





public class Multilevel extends sone{
    public static void main(String[] args) {
        Multilevel ml=new Multilevel();
        ml.plot();
        ml.car();
        ml.toy();
    }
}
