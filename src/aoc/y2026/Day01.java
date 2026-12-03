package aoc.y2026;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class Day01 {

    public static int part1(List<String> input) {
        return multiplyIds(mostCommonIds(input));
    }

    public static int part2(List<String> input) {
        return multiplyIds(leastCommonIds(input));
    }

    private static List<Entry<Integer, Integer>> mostCommonIds(List<String> input) {
        List<Entry<Integer, Integer>> sortedEntries = sortedEntries(input);
        int size = sortedEntries.size();
        return sortedEntries.subList(size - 3, size);
    }

    private static List<Entry<Integer, Integer>> leastCommonIds(List<String> input) {
        return sortedEntries(input).subList(0, 3);
    }

    private static List<Entry<Integer, Integer>> sortedEntries(List<String> input) {
        Map<Integer, Integer> idFrequencies = new HashMap<>();

        for (String line : input) {
            int id = Integer.parseInt(line);
            idFrequencies.merge(id, 1, Integer::sum);
        }

        List<Entry<Integer, Integer>> sortedEntries = new ArrayList<>(idFrequencies.entrySet());
        sortedEntries.sort(Entry.comparingByValue());
        return sortedEntries;
    }

    private static int multiplyIds(List<Entry<Integer, Integer>> ids) {
        int product = 1;

        for (Entry<Integer, Integer> entry : ids) {
            product *= entry.getKey();
        }

        return product;
    }
}
