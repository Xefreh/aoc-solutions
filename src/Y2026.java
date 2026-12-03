import java.io.IOException;
import java.util.List;

import aoc.y2026.Day01;

public class Y2026 {

    public static void run(int day) throws IOException {
        switch (day) {
            case 1 -> {
                List<String> input = Input.read(2026, day);
                IO.println(Day01.part1(input));
                IO.println(Day01.part2(input));
            }
            default -> throw new IllegalArgumentException("No solution for 2026 day %d".formatted(day));
        }
    }
}
