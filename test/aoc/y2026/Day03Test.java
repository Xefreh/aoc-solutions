package aoc.y2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class Day03Test {

    private final Day03 day = new Day03();

    @Test
    void countsATiltedSquareOnlyInPartTwo() {
        List<String> map = List.of(".#.", "#.#", ".#.");

        assertEquals(0, day.part1(map));
        assertEquals(1, day.part2(map));
    }

    @Test
    void countsOverlappingSquaresOfDifferentSizesOnceEach() {
        List<String> map = List.of("###", "###", "###");

        assertEquals(5, day.part1(map));
        assertEquals(6, day.part2(map));
    }

    @Test
    void ignoresANonSquareRectangle() {
        List<String> map = List.of("#.#", "#.#");

        assertEquals(0, day.part1(map));
        assertEquals(0, day.part2(map));
    }
}
