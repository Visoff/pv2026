package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    @Test
    void reversePositiveNumber() {
        assertEquals(321, Main.reverse(123));
    }

    @Test
    void reverseNegativeNumber() {
        assertEquals(-654, Main.reverse(-456));
    }

    @Test
    void reverseNumberWithTrailingZeros() {
        assertEquals(21, Main.reverse(1200));
        assertEquals(-21, Main.reverse(-1200));
    }

    @Test
    void reverseSingleDigitAndZero() {
        assertEquals(0, Main.reverse(0));
        assertEquals(7, Main.reverse(7));
        assertEquals(-7, Main.reverse(-7));
    }
}
