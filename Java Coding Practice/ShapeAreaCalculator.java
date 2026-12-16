import java.util.ArrayList;
import java.util.List;

abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length;
    double width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base;
    double height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeAreaCalculator {
    public static void main(String[] args) {
        // Shape is abstract: it has no meaningful general area implementation.
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5));
        shapes.add(new Rectangle(4, 6));
        shapes.add(new Triangle(8, 5));

        Shape largest = shapes.get(0);
        for (Shape shape : shapes) {
            System.out.printf("%s area = %.2f%n", shape.name, shape.area());
            if (shape.area() > largest.area()) {
                largest = shape;
            }
        }

        System.out.printf("Largest area: %s (%.2f)%n",
                          largest.name, largest.area());
    }
}