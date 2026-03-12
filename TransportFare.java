package LabTask07;
class Transport{
    void fare(){
        System.out.println("Calculating Fare");
    }
}
class Bus extends Transport{
    void fare(){
        int distance = 15;
        int fare = 10;
        int totalFare = distance * fare;
        System.out.println("Bus Fare: Rs. " + totalFare);
    }
}
class Train extends Transport{
    void fare(){
        int distance = 30;
        int fare = 50;
        int totalFare = distance * fare;
        System.out.println("Train Fare: Rs. " + totalFare);
    }
}
class Taxi extends Transport{
    void fare(){
        int baseFare = 100;
        int distance = 15;
        int fare = 10;
        int totalFare = baseFare + (distance * fare);
        System.out.println("Bus Fare: Rs. " + totalFare);
    }
}
public class TransportFare {
    public static void main(String[] args){
        Transport t1 = new Bus();
        t1.fare();
        Transport t2 = new Train();
        t2.fare();
        Transport t3 = new Taxi();
        t3.fare();
    }
}
