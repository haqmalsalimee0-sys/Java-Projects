package week10and11;

import java.math.BigInteger;

public class LargeNumbers {
    public static void main(String[] args) {

        BigInteger a =
                new BigInteger("9223372036854775807");

        BigInteger b =
                new BigInteger("2");

        BigInteger result = a.multiply(b);

        System.out.println(result);
    }
}