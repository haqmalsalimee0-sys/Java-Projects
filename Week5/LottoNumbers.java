package Week5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LottoNumbers {
    public static void main(String[] args) throws FileNotFoundException {

        Scanner fileInput = new Scanner(new File("lotto.txt"));

        boolean[] covered = new boolean[100];

        while (fileInput.hasNextInt()) {
            int number = fileInput.nextInt();

            if (number == 0) {
                break;
            }

            covered[number] = true;
        }

        boolean allCovered = true;

        for (int i = 1; i <= 99; i++) {
            if (!covered[i]) {
                allCovered = false;
                System.out.println(i + " is missing");
            }
        }

        if (allCovered) {
            System.out.println("All numbers are covered.");
        } else {
            System.out.println("Not all numbers are covered.");
        }
    }
}