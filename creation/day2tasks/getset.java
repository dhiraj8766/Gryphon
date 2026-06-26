package com.creation.day2tasks;

public class getset {
    public static void main(String[] args) {

        enc obj = new enc();
        obj.setName("Dhiraj");
        System.out.println(obj.getName());

        System.out.println(new enc("Dhiraj",19,"email","CSE","8766008647"));
    }



}

class enc{
    private String name;
    private int age;
    private String email;
    private String branch;
    private String mobile;

    public enc() {
    }

    public enc(String name, int age, String email, String branch, String mobile) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.branch = branch;
        this.mobile = mobile;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    @Override
    public String toString() {
        return "getset{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                ", branch='" + branch + '\'' +
                ", mobile='" + mobile + '\'' +
                '}';
    }
}