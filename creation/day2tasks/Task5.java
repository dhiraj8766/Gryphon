package com.creation.day2tasks;

public class Task5 {
    public void LargerNum(int a, int b){
        if (a>b){
            System.out.println(a+" a is bigger");
        }else if (b>a){
            System.out.println(b+" b is bigger");
        }else {
            System.out.println("number is equal");
        }
    }

    public static void main(String[] args) {
        Task5 task5 = new Task5();
        task5.LargerNum(5,56);
    }
}
