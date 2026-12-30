
package LabPrograms.shapedriverruntimepoly04;

class Shape {

    double area() {
        return 0;
    }

    public String toString() {
        return "Shape";
    }
}

class Circle extends Shape {

    double radius = 5;

    double area() {
        return 3.14 * radius * radius;
    }

    public String toString() {
        return "Circle";
    }
}

class Rectangle extends Shape {

    double length = 10;
    double width = 5;

    double area() {
        return length * width;
    }

    public String toString() {
        return "Rectangle";
    }
}

class Triangle extends Shape {

    double base = 10;
    double height = 6;

    double area() {
        return 0.5 * base * height;
    }

    public String toString() {
        return "Triangle";
    }
}

public class ShapeDriver {

    public static void main(String[] args) {

        Shape[] shapes = {
                new Circle(),
                new Rectangle(),
                new Triangle()
        };

        for (Shape s : shapes) {

            System.out.println("Shape: " + s);
            System.out.println("Area: " + s.area());
            System.out.println("----------------");
        }
    }
}
