package aoc.y2026;

import aoc.Solution;
import java.util.List;

public class Day04 implements Solution {

    @Override
    public int part1(List<String> input) {
        return input.stream().mapToInt(Day04::minimumInstructions).sum();
    }

    @Override
    public int part2(List<String> input) {
        return minimumInstructions(String.join("", input));
    }

    private static int minimumInstructions(String barcode) {
        for (int size = 1; size < barcode.length(); size++) {
            if (matches(barcode, size)) {
                return size;
            }
        }
        return barcode.length();
    }

    private static boolean matches(String barcode, int size) {
        char[] instructions = new char[size];
        for (int i = 0; i < barcode.length(); i++) {
            char color = barcode.charAt(i);
            if (color == '?') {
                continue;
            }

            int position = i % size;
            if (instructions[position] != '\0' && instructions[position] != color) {
                return false;
            }
            instructions[position] = color;
        }
        return true;
    }
}
