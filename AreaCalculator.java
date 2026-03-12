package LabTask07;
class Shape{
    void area(){
        System.out.println("Area Calculator");
    }
}
class Circle extends Shape{
    int radius = 4;
    void area(){
        double area = 3.142 * radius * radius;
        System.out.println("Area of circle: " + area);
    }
}
class Rectangle extends Shape{
    int length = 8;
    int width = 4;
    void area(){
        double area = length * width;
        System.out.println("Area of rectangle: " + area);
    }
}
class Triangle extends Shape{
    int base = 4;
    int height = 6;
    void area(){
        double area = 0.5 * base * height;
        System.out.println("Area of triangle: " + area);
    }
}
public class AreaCalculator {
    public static void main(String[] args){
        Shape s1 = new Circle();
        s1.area();
        Shape s2 = new Rectangle();
        s2.area();
        Shape s3 = new Triangle();
        s3.area();
    }
}
