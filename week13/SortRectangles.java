package week13;


public class SortRectangles {
    public static void main(String[] args) {

        ComparableRectangle r1 =
                new ComparableRectangle(4, 5);

        ComparableRectangle r2 =
                new ComparableRectangle(3, 6);

        System.out.println(r1.compareTo(r2));
    }
}