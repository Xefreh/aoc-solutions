package aoc;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        int year = args.length > 0 ? Integer.parseInt(args[0]) : 2026;
        int day = args.length > 1 ? Integer.parseInt(args[1]) : 1;

        switch (year) {
            case 2026 -> Y2026.run(day);
            default -> throw new IllegalArgumentException("No solution for year %d".formatted(year));
        }
    }
}
