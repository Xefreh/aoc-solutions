package aoc.y2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class Day01Test {

    private final Day01 day = new Day01();
    private final List<String> input = List.of("2", "7", "3", "5", "2", "7", "3", "2", "7", "2");

    @Test
    void multipliesTheThreeMostFrequentIds() {
        assertEquals(2 * 7 * 3, day.part1(input));
    }

    @Test
    void multipliesTheThreeLeastFrequentIds() {
        assertEquals(5 * 3 * 7, day.part2(input));
    }

    @Test
    void usesEachIdOnceWhenThereAreExactlyThreeDistinctIds() {
        List<String> ids = List.of("12", "3", "12", "5");

        assertEquals(180, day.part1(ids));
        assertEquals(180, day.part2(ids));
    }
}
