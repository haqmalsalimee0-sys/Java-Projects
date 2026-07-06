package week13;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class TestCalendar {

    public static void main(String[] args) {

        GregorianCalendar calendar =
                new GregorianCalendar();

        System.out.println(
                "Year: " +
                        calendar.get(Calendar.YEAR));

        System.out.println(
                "Month: " +
                        calendar.get(Calendar.MONTH));

        System.out.println(
                "Day: " +
                        calendar.get(Calendar.DAY_OF_MONTH));
    }
}