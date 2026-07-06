package week13;

public class TestEdible {

    public static void main(String[] args) {

        Chicken chicken = new Chicken();
        Apple apple = new Apple();

        System.out.println(chicken.howToEat());
        System.out.println(apple.howToEat());
    }
}