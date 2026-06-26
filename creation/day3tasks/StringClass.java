package com.creation.day3tasks;

public class StringClass {
    public static void main(String[] args) {
        String txt="Kunal Katre";

        System.out.println(txt);
        System.out.println("Length: "+txt.length());
        System.out.println("Uppercase: "+txt.toUpperCase());
        System.out.println("Lowercase: "+txt.toLowerCase());
        System.out.println("Character At Index: "+txt.charAt(5));
        System.out.println("Contains Katre: "+txt.contains("Katre"));
        System.out.println("Starts with Kunal: "+txt.startsWith("Kunal"));
        System.out.println("Ends with Katre: "+txt.endsWith("Katre"));
        System.out.println("Index of katre: "+txt.indexOf("Katre"));
        System.out.println("Last index of katre: "+txt.lastIndexOf("Katre"));
        System.out.println("Substring(6): "+ txt.substring(6));
        System.out.println("Substring(6, 10): "+ txt.substring(6, 10));
        String s1 = "Kalimati";
        String s2 = "Kalimati";

        System.out.println("Equals:"+ s1.equals(s2));
        System.out.println("Equals Ignore Case: "+"KALIMATI".equalsIgnoreCase(s1));
        System.out.println("Replace: "+ txt.replace("Kalimati","Nagpur"));
        System.out.println("Is Empty: "+txt.isEmpty());

        String spaces ="    Java    ";
        System.out.println("Trim: '"+spaces+"'" );
        String fruits ="Apple, Mango, Banana";
        String[] arr = fruits.split(",");
        System.out.println("Split result");
        for (String s: arr) {
            System.out.println(s);
        }

        String joined = String.join("_", "Java", "Python", "C++");
        System.out.println("joined: "+joined);
        System.out.println("Repeat: "+"Hi ".repeat(3));



    }
}
