package LabTask07;

class Animal{
    void sound(){
        System.out.println("Animal makes sound");
    }
}
class Dog extends Animal {
    void sound(){
        System.out.println("Dog barks");
    }
}
class Cat extends Animal {
    void sound(){
        System.out.println("Cat meows");
    }
}
class Cow extends Animal {
    void sound(){
        System.out.println("Cow moos");
    }
}
public class AnimalSounds {
    public static void main(String[] args){
        Animal a1 = new Dog();
        a1.sound();
        Animal a2 = new Cat();
        a2.sound();
        Animal a3 = new Cow();
        a3.sound();
    }
}