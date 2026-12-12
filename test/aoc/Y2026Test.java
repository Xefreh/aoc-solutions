package aoc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class Y2026Test {

    @Test
    void rejectsUnsupportedDayBeforeReadingInput() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> Y2026.run(99));

        assertEquals("No solution for 2026 day 99", error.getMessage());
    }
}
