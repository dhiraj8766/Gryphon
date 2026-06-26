package com.creation.day3tasks;



abstract class Notification{
    abstract void sendMessage();
}

class EmailNotification extends Notification{
    void sendMessage(){
        System.out.println("Email Notification");

    }
}

class SMSNotification extends Notification{
    void sendMessage(){
        System.out.println("SMS Notification");
    }
}

public class Task008 {
    public static void main(String[] args) {
        Notification email = new EmailNotification();
        Notification sms = new SMSNotification();

        email.sendMessage();
        sms.sendMessage();
    }
}
