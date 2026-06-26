package com.creation.day5tasks;

import java.util.LinkedHashMap;

public class LinkedHashMapDemo {
    public static void main(String[] args) {
        LinkedHashMap<Integer,String> h2 = new LinkedHashMap<Integer,String>();
        h2.put(200, "Kunal");
        h2.put(177, "Dhiraj");
        h2.put(198, "Krushnam");
        h2.put(1, "Durgesh_Bai");
        h2.put(2, "Jasmine");

        System.out.println(h2);

        System.out.println(h2.get(200));
    }
}
