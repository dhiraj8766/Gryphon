package com.creation.day5tasks;

import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> h = new HashMap<Integer, String>();
        h.put(200, "Kunal");
        h.put(177, "Dhiraj");
        h.put(198, "Krushnam");
        h.put(1, "Durgesh_Bai");
        h.put(2, "Jasmine");

        System.out.println(h);

        System.out.println(h.get(200));
    }
}
