package aoc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void rejectsUnsupportedYear() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> Main.main(new String[] {"2025"}));

        assertEquals("No solution for year 2025", error.getMessage());
    }

    @Test
    void rejectsNonNumericDay() {
        assertThrows(NumberFormatException.class, () -> Main.main(new String[] {"2026", "abc"}));
    }
}
