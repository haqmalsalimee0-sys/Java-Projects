package week6and7;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Weather {

    public static void main(String[] args)
            throws FileNotFoundException {

        Scanner input = new Scanner(new File("weather.txt"));

        double[] totalTemp = new double[10];
        double[] totalHumidity = new double[10];
        int[] count = new int[10];

        while (input.hasNext()) {

            int day = input.nextInt();
            int hour = input.nextInt();
            double temp = input.nextDouble();
            double humidity = input.nextDouble();

            totalTemp[day - 1] += temp;
            totalHumidity[day - 1] += humidity;
            count[day - 1]++;
        }

        for (int i = 0; i < 10; i++) {
            System.out.println(
                    "Day " + (i + 1)
                            + " Avg Temp = "
                            + (totalTemp[i] / count[i])
                            + " Avg Humidity = "
                            + (totalHumidity[i] / count[i]));
        }
    }
}