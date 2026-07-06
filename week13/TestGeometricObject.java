package week13;

public class TestGeometricObject {
    public static void main(String[] args) {
        Circle c = new Circle(5);

        System.out.println("Area: " + c.getArea());
        System.out.println("Perimeter: " + c.getPerimeter());
    }
}