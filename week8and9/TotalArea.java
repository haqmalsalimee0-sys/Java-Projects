package week8and9;
public class TotalArea {

    public static void main(String[] args) {

        CircleWithPrivateDataFields[] circles =
                new CircleWithPrivateDataFields[5];

        for (int i = 0; i < circles.length; i++) {
            circles[i] =
                    new CircleWithPrivateDataFields(i + 1);
        }

        double totalArea = 0;

        for (int i = 0; i < circles.length; i++) {
            totalArea += circles[i].getArea();
        }

        System.out.println("Total Area = " + totalArea);
    }
}