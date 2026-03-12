package LabTask07;
class SmartDevice{
    void turnOn(){
        System.out.println("Device is turning on");
    }
}
class SmartLight extends SmartDevice{
    void turnOn(){
        System.out.println("Smart light is turned on");
    }
}
class SmartFan extends SmartDevice{
    void turnOn(){
        System.out.println("Smart Fan is turned on");
    }
}
class SmartAC extends SmartDevice{
    void turnOn(){
        System.out.println("Smart AC is turned on");
    }
}
public class SmartHomeSystem {
    public static void main(String[] args){
        SmartDevice[] devices = new SmartDevice[3];
        devices[0] = new SmartLight();
        devices[1] = new SmartFan();
        devices[2] = new SmartAC();
        for(int i = 0; i < 3; i++){
            devices[i].turnOn();
        }
    }
}
