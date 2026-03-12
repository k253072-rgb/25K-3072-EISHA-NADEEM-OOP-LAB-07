package LabTask07;

class Restaurant{
    void calculateDeliveryFee(double distance){
        System.out.println("Calculating Delivery Fee");
    }
}
class FastFoodRestaurant extends Restaurant{
    void calculateDeliveryFee(double distance) {
        double fee = distance * 15;
        System.out.println("Fast Food Delivery Fee: Rs. " + fee);
    }
}
class FineDiningRestaurant extends Restaurant{
    void calculateDeliveryFee(double distance) {
        double fee = 50 + (distance * 20);
        System.out.println("Fine Dining Delivery Fee: Rs. " + fee);
    }
}
class CafeRestaurant extends Restaurant{
    void calculateDeliveryFee(double distance) {
        double fee = 30 + (distance * 10);
        System.out.println("Cafe Delivery Fee: Rs. " + fee);
    }
}
public class DeliveryFee {
    public static void main(String[] args){
        Restaurant r1 = new FastFoodRestaurant();
        r1.calculateDeliveryFee(25.5);
        Restaurant r2 = new FineDiningRestaurant();
        r2.calculateDeliveryFee(15.0);
        Restaurant r3 = new CafeRestaurant();
        r3.calculateDeliveryFee(21.7);
    }
}
