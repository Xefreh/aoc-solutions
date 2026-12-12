package aoc.y2026;

import aoc.Solution;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

public class Day01 implements Solution {

    @Override
    public int part1(List<String> input) {
        return multiplyIds(mostCommonIds(input));
    }

    @Override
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
        return ids.stream().mapToInt(Entry::getKey).reduce(1, (product, id) -> product * id);
    }
}
