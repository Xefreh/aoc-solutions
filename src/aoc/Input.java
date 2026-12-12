package aoc;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

public class Input {

    public static List<String> read(int year, int day) throws IOException {
        String filename = "day%02d.txt".formatted(day);
        Path path = Path.of("inputs", String.valueOf(year), filename);

        try {
            return Files.readAllLines(path);
        } catch (NoSuchFileException exception) {
            throw new IllegalArgumentException("Input file not found: " + path, exception);
        }
    }
}
