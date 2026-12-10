import java.io.IOException;
import java.util.List;

import aoc.y2026.Day01;
import aoc.y2026.Day02;
import aoc.y2026.Day03;

public class Y2026 {

    public static void run(int day) throws IOException {
    	List<String> input = Input.read(2026, day);
    	
        switch (day) {
            case 1 -> {
                IO.println(Day01.part1(input));
                IO.println(Day01.part2(input));
            }
            case 2 -> {
            	IO.println(Day02.part1(input));
            	IO.println(Day02.part2(input));
            }
            case 3 -> {
            	IO.println(Day03.part1(input));
            	IO.println(Day03.part2(input));
            }
            default -> throw new IllegalArgumentException("No solution for 2026 day %d".formatted(day));
        }
    }
}
