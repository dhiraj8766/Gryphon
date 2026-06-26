package com.creation.day3tasks;

public class ExceptionHandlingDemo {
    int x= 10;
    int y= 0;

    int result = x/0;

    public static void main(String[] args) {
        int x= 10;
        int y= 0;

        try {
            int result = x / 0;
        }catch(Exception e) {
            System.out.println("Can not devide by 0");
            System.out.println(e.getMessage());
        }
    }
}
