package week6and7;

public class TotalScore {

    public static void main(String[] args) {

        double[][][] scores = {
                {{7.5,20.5},{9.0,22.5},{15,33.5}},
                {{4.5,21.5},{9.0,22.5},{15,34.5}},
                {{6.5,30.5},{9.4,10.5},{11,33.5}}
        };

        for (int student = 0; student < scores.length; student++) {

            double total = 0;

            for (int exam = 0; exam < scores[student].length; exam++) {
                for (int part = 0; part < scores[student][exam].length; part++) {
                    total += scores[student][exam][part];
                }
            }

            System.out.println("Student " + student +
                    " total score = " + total);
        }
    }
}