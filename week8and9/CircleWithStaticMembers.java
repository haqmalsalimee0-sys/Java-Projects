package week8and9;

public class CircleWithStaticMembers {

    double radius;
    static int numberOfObjects = 0;

    CircleWithStaticMembers() {
        radius = 1;
        numberOfObjects++;
    }

    CircleWithStaticMembers(double newRadius) {
        radius = newRadius;
        numberOfObjects++;
    }

    double getArea() {
        return radius * radius * Math.PI;
    }

    static int getNumberOfObjects() {
        return numberOfObjects;
    }
}