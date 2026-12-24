package oop;

abstract class shapes {
    private final String name;

    shapes(String name) {
        this.name = name;
    }

    abstract double area();

    String describe() {
        return name + " with area " + String.format("%.2f", area());
    }
}

class circle extends shapes {
    private final double radius;

    circle(double radius) {
        super("circle");
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class rectangle extends shapes {
    private final double length, width;

    rectangle(double length, double width) {
        super("rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

public class shape {
    public static void main(String[] args) {
        shapes[] items = { new circle(1), new rectangle(3, 5) };
        for (shapes s : items) {
            System.out.println(s.describe());
        }
    }
}