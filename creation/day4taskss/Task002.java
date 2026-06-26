package com.creation.day4taskss;


import java.util.ArrayList;

class ArrayListDemo2{
    void show(){
        ArrayList<Integer> marks = new ArrayList<Integer>();
        marks.add(25);
        marks.add(26);
        marks.add(27);
        marks.add(21);
        marks.add(29);

        System.out.println(marks);
        marks.remove(2);
        System.out.println(marks);

    }

}


public class Task002 {
    public static void main(String[] args) {
        ArrayListDemo2 obj = new ArrayListDemo2();
        obj.show();
    }
}
