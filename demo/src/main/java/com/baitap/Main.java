package com.baitap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap chieu rong: ");
        double width = scanner.nextDouble();

        System.out.print("Nhap chieu dai: ");
        double height = scanner.nextDouble();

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

        IShape triangle = new Triangle(3, 4, 5);
        System.out.println("Shape: " + triangle.getName());
        System.out.println("Area: " + triangle.getArea());
        System.out.println("Perimeter: " + triangle.getPerimeter());
    }
}