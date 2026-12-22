package app;

import shapes.Circle;
import shapes.Rectangle;
import shapes.Triangle;

public class Main {

    public static void main(String[] args) {

        Circle c = new Circle(5);
        Rectangle r = new Rectangle(10, 5);
        Triangle t = new Triangle(8, 6);

        System.out.println("SHAPE LIBRARY");
        System.out.println("--------------------");

        System.out.println("Circle Area: " + c.calculateArea());
        System.out.println("Circle Circumference: " + c.calculateCircumference());

        System.out.println("Rectangle Area: " + r.calculateArea());
        System.out.println("Rectangle Perimeter: " + r.calculatePerimeter());

        System.out.println("Triangle Area: " + t.calculateArea());
    }
}