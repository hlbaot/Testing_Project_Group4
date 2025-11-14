package test;

import main.NextDay;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class NextDayTest {

    @Test
    void TC_001() {
        assertEquals("02/01/2024", NextDay.getNextDate(1, 1, 2024));
    }

    @Test
    void TC_002() {
        assertEquals("01/02/2024", NextDay.getNextDate(31, 1, 2024));
    }

    @Test
    void TC_003() {
        assertEquals("01/03/2023", NextDay.getNextDate(28, 2, 2023));
    }

    @Test
    void TC_004() {
        assertEquals("01/03/2024", NextDay.getNextDate(29, 2, 2024));
    }

    @Test
    void TC_005() {
        assertEquals("01/05/2024", NextDay.getNextDate(30, 4, 2024));
    }

    @Test
    void TC_006() {
        assertEquals("01/01/2025", NextDay.getNextDate(31, 12, 2024));
    }

    @Test
    void TC_007() {
        assertEquals("Invalid day", NextDay.getNextDate(0, 5, 2024));
    }

    @Test
    void TC_008() {
        assertEquals("Invalid day", NextDay.getNextDate(32, 5, 2024));
    }

    @Test
    void TC_009() {
        assertEquals("Invalid day", NextDay.getNextDate(31, 4, 2024));
    }

    @Test
    void TC_010() {
        assertEquals("Invalid day", NextDay.getNextDate(29, 2, 2023));
    }

    @Test
    void TC_011() {
        assertEquals("16/06/2024", NextDay.getNextDate(15, 6, 2024));
    }

    @Test
    void TC_012() {
        assertEquals("29/02/2024", NextDay.getNextDate(28, 2, 2024));
    }

    @Test
    void TC_013() {
        assertEquals("01/07/2024", NextDay.getNextDate(30, 6, 2024));
    }

    @Test
    void TC_014() {
        assertEquals("01/08/2024", NextDay.getNextDate(31, 7, 2024));
    }

    @Test
    void TC_015() {
        assertEquals("01/09/2024", NextDay.getNextDate(31, 8, 2024));
    }

    @Test
    void TC_016() {
        assertEquals("01/10/2024", NextDay.getNextDate(30, 9, 2024));
    }

    @Test
    void TC_017() {
        assertEquals("01/11/2024", NextDay.getNextDate(31, 10, 2024));
    }

    @Test
    void TC_018() {
        assertEquals("01/12/2024", NextDay.getNextDate(30, 11, 2024));
    }

    @Test
    void TC_019() {
        assertEquals("16/12/2024", NextDay.getNextDate(15, 12, 2024));
    }

    @Test
    void TC_020() {
        assertEquals("01/01/2024", NextDay.getNextDate(31, 12, 2023));
    }

    @Test
    void TC_021() {
        assertEquals("Invalid day", NextDay.getNextDate(31, 2, 2024));
    }

    @Test
    void TC_022() {
        assertEquals("Invalid day", NextDay.getNextDate(29, 2, 1900));
    }

    @Test
    void TC_023() {
        assertEquals("29/02/2000", NextDay.getNextDate(28, 2, 2000));
    }

    @Test
    void TC_024() {
        assertEquals("01/01/2000", NextDay.getNextDate(31, 12, 1999));
    }

    @Test
    void TC_025() {
        assertEquals("16/08/2024", NextDay.getNextDate(15, 8, 2024));
    }
}
