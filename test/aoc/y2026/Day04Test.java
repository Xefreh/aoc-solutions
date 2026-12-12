package aoc.y2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class Day04Test {

    private final Day04 day = new Day04();

    @Test
    void sumsMinimumLengthsForTheExample() {
        List<String> input = List.of("rgbrgbrgbr", "?rv", "o??v???y", "??bg?v??", "??b?????", "???");

        assertEquals(16, day.part1(input));
    }

    @Test
    void keepsKnownColorsAcrossUnknowns() {
        assertEquals(3, day.part1(List.of("r?g")));
    }

    @Test
    void usesOneInstructionForAnUnreadableBarcode() {
        assertEquals(1, day.part1(List.of("???")));
    }

    @Test
    void continuesThePatternAcrossLinesOnlyInPartTwo() {
        List<String> input = List.of("rg?", "rg");

        assertEquals(4, day.part1(input));
        assertEquals(3, day.part2(input));
    }
}
