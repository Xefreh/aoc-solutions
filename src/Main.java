import aoc.y2026.Day01;

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        int year = args.length > 0 ? Integer.parseInt(args[0]) : 2026;
        int day = args.length > 1 ? Integer.parseInt(args[1]) : 1;
        List<String> input = Input.read(year, day);

        if (year == 2026) {
        	if (day == 1) {
        		IO.println(Day01.part1(input));
                IO.println(Day01.part2(input));
        	}
            return;
        }

        throw new IllegalArgumentException("No solution for %d day %d".formatted(year, day));
    }
}
