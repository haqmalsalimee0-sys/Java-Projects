package week13;

import java.util.Arrays;

public class SortComparableObjects {

    public static void main(String[] args) {

        Integer[] numbers = {9, 5, 2, 8, 1};

        Arrays.sort(numbers);

        for (int n : numbers) {
            System.out.print(n + " ");
        }
    }
}