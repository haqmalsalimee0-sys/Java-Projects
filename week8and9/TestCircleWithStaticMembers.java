package week8and9;

public class TestCircleWithStaticMembers {

    public static void main(String[] args) {

        System.out.println(
                CircleWithStaticMembers.getNumberOfObjects());

        CircleWithStaticMembers c1 =
                new CircleWithStaticMembers();

        CircleWithStaticMembers c2 =
                new CircleWithStaticMembers(5);

        System.out.println(
                CircleWithStaticMembers.getNumberOfObjects());
    }
}