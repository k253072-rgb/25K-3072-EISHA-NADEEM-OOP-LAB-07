package LabTask07;

class Notification{
    void send(){
        System.out.println("Sending notification");
    }
}
class EmailNotification extends Notification{
    void send(){
        System.out.println("Sending Email notification");
    }
}
class SMSNotification extends Notification{
    void send(){
        System.out.println("Sending SMS notification");
    }
}
class PushNotification extends Notification{
    void send(){
        System.out.println("Sending Push notification");
    }
}
public class NotificationMessage {
    public static void main(String[] args){
        Notification n1 = new EmailNotification();
        n1.send();
        Notification n2 = new SMSNotification();
        n2.send();
        Notification n3 = new PushNotification();
        n3.send();
    }
}
