package LabTask07;
class Ride{
    void calculateFare(double distance){
        System.out.println("Ride Fare Calculator");
    }
}
class BikeRide extends Ride{
    void calculateFare(double distance){
        double fare = 50 + (distance * 10);                // 50 is base fare
        System.out.println("Bike Ride Fare: Rs. " + fare);
    }
}
class CarRide extends Ride{
    void calculateFare(double distance){
        double fare = 50 + (distance * 20);                 // 50 is base fare
        System.out.println("Car Ride Fare: Rs. " + fare);
    }
}
class LuxuryRide extends Ride{
    void calculateFare(double distance){
        double fare = 50 + (distance * 30);                  // 50 is base fare
        System.out.println("Luxury Ride Fare: Rs. " + fare);
    }
}
public class RideSharingApplication {
    public static void main(String[] args){
        Ride r1 = new BikeRide();
        r1.calculateFare(10.0);
        Ride r2 = new CarRide();
        r2.calculateFare(15.5);
        Ride r3 = new LuxuryRide();
        r3.calculateFare(20.0);
    }
}
