package week6and7;

import java.util.Scanner;

public class GuessBirthdayUsingArray {

    public static void main(String[] args) {

        int[][][] sets = {
                {{1,3,5,7},{9,11,13,15}},
                {{2,3,6,7},{10,11,14,15}},
                {{4,5,6,7},{12,13,14,15}},
                {{8,9,10,11},{12,13,14,15}},
                {{16,17,18,19},{20,21,22,23}}
        };

        Scanner input = new Scanner(System.in);

        int day = 0;

        for (int i = 0; i < sets.length; i++) {

            System.out.println("Is your birthday in set "
                    + (i + 1) + "?");
            System.out.print("Enter 1 for Yes and 0 for No: ");

            int answer = input.nextInt();

            if (answer == 1) {
                day += Math.pow(2, i);
            }
        }

        System.out.println("Your birthday is " + day);
    }
}