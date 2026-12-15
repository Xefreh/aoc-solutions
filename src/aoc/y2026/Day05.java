package aoc.y2026;

import aoc.Solution;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.UnaryOperator;

public class Day05 implements Solution {

    private static final int MAX_PRESSES = 3;
    private static final int MAX_DISPLAY = 9999;

    @Override
    public int part1(List<String> input) {
        Set<String> displays = new HashSet<>();
        exploreLimited("0", MAX_PRESSES, parseButtons(input), displays);
        return sum(displays);
    }

    @Override
    public int part2(List<String> input) {
        Set<String> displays = new HashSet<>();
        exploreAll("0", parseButtons(input), displays);
        return sum(displays);
    }

    private void exploreLimited(
            String display, int remaining, List<UnaryOperator<String>> buttons, Set<String> displays) {
        displays.add(display);
        if (remaining == 0) {
            return;
        }

        for (UnaryOperator<String> button : buttons) {
            exploreLimited(button.apply(display), remaining - 1, buttons, displays);
        }
    }

    private void exploreAll(String display, List<UnaryOperator<String>> buttons, Set<String> displays) {
        if (Integer.parseInt(display) > MAX_DISPLAY || !displays.add(display)) {
            return;
        }

        for (UnaryOperator<String> button : buttons) {
            exploreAll(button.apply(display), buttons, displays);
        }
    }

    private int sum(Set<String> displays) {
        return displays.stream().mapToInt(Integer::parseInt).sum();
    }

    private List<UnaryOperator<String>> parseButtons(List<String> input) {
        return Arrays.stream(input.getFirst().split(" ")).map(this::parseButton).toList();
    }

    private UnaryOperator<String> parseButton(String token) {
        String label = token.substring(1, token.length() - 1);
        if (label.contains("->")) {
            String[] parts = label.split("->");
            return display -> display.replace(parts[0], parts[1]);
        }
        if (label.startsWith("*")) {
            int factor = Integer.parseInt(label.substring(1));
            return display -> Integer.toString(Integer.parseInt(display) * factor);
        }
        if (label.startsWith("/")) {
            int divisor = Integer.parseInt(label.substring(1));
            return display -> Integer.toString(Integer.parseInt(display) / divisor);
        }

        return switch (label) {
            case "oct" -> display -> Integer.toOctalString(Integer.parseInt(display));
            case "bksp" -> display -> display.length() == 1 ? "0" : display.substring(0, display.length() - 1);
            default -> display -> display.equals("0") ? label : display + label;
        };
    }
}
