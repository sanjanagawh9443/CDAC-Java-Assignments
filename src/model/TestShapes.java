

package model;

public class TestShapes {
    public static void main(String[] args) {
        // Test Circle
        Circle c = new Circle("Red", 10);
        System.out.println(c.toString());
        System.out.println("Circle Area: " + c.calcArea());
        System.out.println("-------------------------");

        // Test Rectangle
        Rectangle r = new Rectangle("Blue", 10, 5);
        System.out.println(r.toString());
        System.out.println("Rectangle Area: " + r.calcArea());
        System.out.println("-------------------------");

        // Test Triangle
        Triangle t = new Triangle("Green", 3, 4, 5, 6);
        System.out.println(t.toString());
        System.out.println("Triangle Area: " + t.calcArea());
    }
}

