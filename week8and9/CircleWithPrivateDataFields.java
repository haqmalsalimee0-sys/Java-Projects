package week8and9;
public class CircleWithPrivateDataFields {

    private double radius = 1;

    public CircleWithPrivateDataFields() {
    }

    public CircleWithPrivateDataFields(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius >= 0)
            this.radius = radius;
    }

    public double getArea() {
        return radius * radius * Math.PI;
    }
}