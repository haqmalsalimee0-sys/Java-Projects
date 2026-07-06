package Week5;

public class CountLettersInArray {
    public static void main(String[] args) {

        char[] letters = new char[100];
        int[] counts = new int[26];

        for (int i = 0; i < letters.length; i++) {
            letters[i] = (char) ('a' + (int) (Math.random() * 26));
            counts[letters[i] - 'a']++;
        }

        System.out.println("Generated letters:");

        for (int i = 0; i < letters.length; i++) {
            System.out.print(letters[i] + " ");

            if ((i + 1) % 20 == 0) {
                System.out.println();
            }
        }

        System.out.println("\n\nLetter counts:");

        for (int i = 0; i < counts.length; i++) {
            System.out.println((char) ('a' + i) + ": " + counts[i]);
        }
    }
}