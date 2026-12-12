package aoc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class InputTest {

    @Test
    void readsAllLinesFromZeroPaddedDayFile() throws IOException {
        Path file = Path.of("inputs", "2026", "day01.txt");

        assertEquals(Files.readAllLines(file), Input.read(2026, 1));
    }

    @Test
    void reportsThePathOfAMissingFile() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> Input.read(0, 7));

        assertEquals("Input file not found: " + Path.of("inputs", "0", "day07.txt"), error.getMessage());
    }
}
