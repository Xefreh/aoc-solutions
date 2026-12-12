package aoc.y2026;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import aoc.Solution;

public class Day01 implements Solution {

    public int part1(List<String> input) {
        return multiplyIds(mostCommonIds(input));
    }

    public int part2(List<String> input) {
        return multiplyIds(leastCommonIds(input));
    }

    private List<Entry<Integer, Integer>> mostCommonIds(List<String> input) {
        var sortedEntries = sortedEntries(input);
        var size = sortedEntries.size();
        return sortedEntries.subList(size - 3, size);
    }

    private List<Entry<Integer, Integer>> leastCommonIds(List<String> input) {
        return sortedEntries(input).subList(0, 3);
    }

    private List<Entry<Integer, Integer>> sortedEntries(List<String> input) {
        var idFrequencies = new HashMap<Integer, Integer>();

        for (var line : input) {
            var id = Integer.parseInt(line);
            idFrequencies.merge(id, 1, Integer::sum);
        }

        var sortedEntries = new ArrayList<>(idFrequencies.entrySet());
        sortedEntries.sort(Entry.comparingByValue());
        return sortedEntries;
    }

    private int multiplyIds(List<Entry<Integer, Integer>> ids) {
        var product = 1;

        for (var entry : ids) {
            product *= entry.getKey();
        }

        return product;
    }
}
