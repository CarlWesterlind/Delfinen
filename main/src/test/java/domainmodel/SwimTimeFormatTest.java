package domainmodel;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SwimTimeFormatTest {

    @Test
    void parseValidTime() {
        String input = "1:05.32";
        int expected = 6532;

        int actual = SwimTimeFormat.parse(input);

        assertEquals(expected, actual);
    }

    @Test
    void formatValidTime() {
        int input = 6532;
        String expected = "1:05.32";

        String actual = SwimTimeFormat.format(input);

        assertEquals(expected, actual);
    }

    @Test
    void parseTimeWithoutMinutes() {
        String input = "45.32";
        int expected = 4532;

        int actual = SwimTimeFormat.parse(input);

        assertEquals(expected, actual);
    }

    @Test
    void parseTimeWithWhitespace() {
        String input = " 1:05.32 ";
        int expected = 6532;

        int actual = SwimTimeFormat.parse(input);

        assertEquals(expected, actual);
    }

    @Test
    void parseMinimumTime() {
        String input = "0:00.01";
        int expected = 1;

        int actual = SwimTimeFormat.parse(input);

        assertEquals(expected, actual);
    }

    @Test
    void rejectZeroTime() {
        String input = "0:00.00";

        assertThrows(IllegalArgumentException.class,
                () -> SwimTimeFormat.parse(input));
    }

    @Test
    void rejectNegativeTime() {
        String input = "-1:05.32";

        assertThrows(IllegalArgumentException.class,
                () -> SwimTimeFormat.parse(input));
    }

    @Test
    void rejectInvalidSeconds() {
        String input = "1:60.32";

        assertThrows(IllegalArgumentException.class,
                () -> SwimTimeFormat.parse(input));
    }

    @Test
    void rejectInvalidHundredths() {
        String input = "1:05.3";

        assertThrows(IllegalArgumentException.class,
                () -> SwimTimeFormat.parse(input));
    }

    @Test
    void rejectInvalidText() {
        String input = "1:ab.32";

        assertThrows(IllegalArgumentException.class,
                () -> SwimTimeFormat.parse(input));
    }
}