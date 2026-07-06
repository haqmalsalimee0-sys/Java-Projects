package week8and9;

public class TestSimpleCircle {
    public static void main(String[] args) {

        Circle circle1 = new Circle();

        System.out.println("Radius: " + circle1.radius);
        System.out.println("Area: " + circle1.getArea());
        System.out.println("Perimeter: " + circle1.getPerimeter());

        Circle circle2 = new Circle(25);

        System.out.println("\nRadius: " + circle2.radius);
        System.out.println("Area: " + circle2.getArea());
        System.out.println("Perimeter: " + circle2.getPerimeter());
    }
}