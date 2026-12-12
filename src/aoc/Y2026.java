package aoc;

import java.io.IOException;
import java.util.Map;

import aoc.y2026.Day01;
import aoc.y2026.Day02;
import aoc.y2026.Day03;

public class Y2026 {

    public static void run(int day) throws IOException {
        var solutions = Map.of(
                1, new Day01(),
                2, new Day02(),
                3, new Day03());
        var solution = solutions.get(day);

        if (solution == null) {
            throw new IllegalArgumentException("No solution for 2026 day " + day);
        }

        var input = Input.read(2026, day);

        System.out.println(solution.part1(input));
        System.out.println(solution.part2(input));
    }
}
