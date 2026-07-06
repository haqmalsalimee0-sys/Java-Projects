package week6and7;

public class FindNearestPoints {

    public static void main(String[] args) {

        double[][] points = {
                {-1, 3},
                {-1, -1},
                {1, 1},
                {2, 0.5},
                {2, -1},
                {3, 3}
        };

        int p1 = 0;
        int p2 = 1;

        double shortestDistance =
                distance(points[p1][0], points[p1][1],
                        points[p2][0], points[p2][1]);

        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {

                double d =
                        distance(points[i][0], points[i][1],
                                points[j][0], points[j][1]);

                if (d < shortestDistance) {
                    shortestDistance = d;
                    p1 = i;
                    p2 = j;
                }
            }
        }

        System.out.println("The closest two points are "
                + "(" + points[p1][0] + ", " + points[p1][1] + ") and "
                + "(" + points[p2][0] + ", " + points[p2][1] + ")");

        System.out.println("Distance = " + shortestDistance);
    }

    public static double distance(double x1, double y1,
                                  double x2, double y2) {

        return Math.sqrt(
                Math.pow(x2 - x1, 2) +
                        Math.pow(y2 - y1, 2));
    }
}