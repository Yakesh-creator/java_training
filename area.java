
package day14;

class Shape {

    double calculateArea() {
        return 0;
    }
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {

    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double calculateArea() {
        return length * breadth;
    }
}

class Triangle extends Shape {

    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double calculateArea() {
        return 0.5 * base * height;
    }
}

public class area {

    public static void main(String[] args) {

        Shape s;

        // Circle
        s = new Circle(7);
        double circleArea = s.calculateArea();

        // Rectangle
        s = new Rectangle(10, 5);
        double rectangleArea = s.calculateArea();

        // Triangle
        s = new Triangle(8, 6);
        double triangleArea = s.calculateArea();

        // Display all areas
        System.out.println("Circle Area: " + circleArea);
        System.out.println("Rectangle Area: " + rectangleArea);
        System.out.println("Triangle Area: " + triangleArea);

        // Find highest area
        double highest = Math.max(circleArea,
                 Math.max(rectangleArea, triangleArea));

        System.out.println("Highest Area: " + highest);

        if (highest == circleArea) {
            System.out.println("Shape: Circle");
        }
        else if (highest == rectangleArea) {
            System.out.println("Shape: Rectangle");
         }
        else {
            System.out.println("Shape: Triangle");
        }            

    }
}
