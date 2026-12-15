package aoc;

import aoc.y2026.Day01;
import aoc.y2026.Day02;
import aoc.y2026.Day03;
import aoc.y2026.Day04;
import aoc.y2026.Day05;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class Y2026 {

    public static void run(int day) throws IOException {
        Map<Integer, Solution> solutions = Map.of(
                1, new Day01(),
                2, new Day02(),
                3, new Day03(),
                4, new Day04(),
                5, new Day05());
        Solution solution = solutions.get(day);

        if (solution == null) {
            throw new IllegalArgumentException("No solution for 2026 day " + day);
        }

        List<String> input = Input.read(2026, day);

        System.out.println(solution.part1(input));
        System.out.println(solution.part2(input));
    }
}
