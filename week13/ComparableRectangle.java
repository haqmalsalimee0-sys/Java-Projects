package week13;

class ComparableRectangle
        implements Comparable<ComparableRectangle> {

    private double width;
    private double height;

    public ComparableRectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    @Override
    public int compareTo(ComparableRectangle other) {

        if (getArea() > other.getArea())
            return 1;
        else if (getArea() < other.getArea())
            return -1;
        else
            return 0;
    }
}
