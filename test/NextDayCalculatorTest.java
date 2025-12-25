import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class NextDayCalculatorTest {

    @org.junit.jupiter.api.Test
    void testGetNextDay() {
        int date = 1;
        int month = 1;
        int year = 2022;

        int[] resutl = NextDayCalculator.getNextDay(date, month, year);
        assertEquals(2, resutl[0]);
        assertEquals(1, resutl[1]);
        assertEquals(2022, resutl[2]);

    }

   @org.junit.jupiter.api.Test
    void testLastDayOfMonth31() {
        assertArrayEquals(
                new int[]{1, 2, 2022},
                NextDayCalculator.getNextDay(31, 1, 2022)
        );
    }

   @org.junit.jupiter.api.Test
    void testFebruaryNonLeapYear() {
        assertArrayEquals(
                new int[]{1, 3, 2023},
                NextDayCalculator.getNextDay(28, 2, 2023)
        );
    }

   @org.junit.jupiter.api.Test
    void testFebruaryLeapYear() {
        assertArrayEquals(
                new int[]{1, 3, 2024},
                NextDayCalculator.getNextDay(29, 2, 2024)
        );
    }

   @org.junit.jupiter.api.Test
    void testEndOfYear() {
        assertArrayEquals(
                new int[]{1, 1, 2023},
                NextDayCalculator.getNextDay(31, 12, 2022)
        );
    }

}