package week10and11;

public class SplitExample {
    public static void main(String[] args) {

        String[] tokens =
                "Java#HTML#Perl".split("#");

        for (String token : tokens) {
            System.out.println(token);
        }
    }
}
