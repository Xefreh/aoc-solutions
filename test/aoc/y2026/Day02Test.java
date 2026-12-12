package aoc.y2026;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class Day02Test {

    private final Day02 day = new Day02();

    @Test
    void visitsWaypointsInInputOrder() {
        assertEquals(5, day.part1(List.of("ov")));
    }

    @Test
    void visitsTheFarthestWaypointFirstAndWrapsAround() {
        assertEquals(7, day.part2(List.of("ov")));
    }

    @Test
    void countsAFullLapForARepeatedColor() {
        List<String> input = List.of("oov");

        assertEquals(11, day.part1(input));
        assertEquals(13, day.part2(input));
    }

    @Test
    void rejectsUnknownColors() {
        List<String> input = List.of("x");

        assertThrows(IllegalArgumentException.class, () -> day.part1(input));
        assertThrows(IllegalArgumentException.class, () -> day.part2(input));
    }
}
