package com.baitap;

public class Main {
    public static void main(String[] args) {

        IShape rectangle = new Rectangle(5, 10);
        System.out.println("Shape: " + rectangle.getName());
        System.out.println("Area: " + rectangle.getArea());
        System.out.println("Perimeter: " + rectangle.getPerimeter());

        IShape square = new Square(7);
        System.out.println("Shape: " + square.getName());
        System.out.println("Area: " + square.getArea());
        System.out.println("Perimeter: " + square.getPerimeter());

        IShape circle = new Circle(5);
        System.out.println("Shape: " + circle.getName());
        System.out.println("Area: " + circle.getArea());
        System.out.println("Perimeter: " + circle.getPerimeter());
    }
}