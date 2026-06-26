package com.creation.day4taskss;


import java.util.ArrayList;

class Cities{
    void show(){
        ArrayList<String> cities = new ArrayList<String>();

        cities.add("Nagpur");
        cities.add("Pune");
        cities.add("Mumbai");
        cities.add("Sao Paulo");
        cities.add("Rio Grande");

        System.out.println(cities);
        for(String s: cities){
            System.out.println(s);
        }

        System.out.println(cities.size());

    }
}

public class Task001 {
    public static void main(String[] args) {
        Cities cities = new Cities();
        cities.show();
    }
}
