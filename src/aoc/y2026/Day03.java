package aoc.y2026;

import aoc.Solution;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day03 implements Solution {

    private record TreeCoord(int x, int y) {}

    @Override
    public int part1(List<String> map) {
        int count = 0;
        for (int y = 0; y < map.size(); y++) {
            List<TreeCoord> trees = treesInRow(map.get(y), y);
            for (int i = 0; i < trees.size(); i++) {
                int left = trees.get(i).x();
                for (int j = i + 1; j < trees.size(); j++) {
                    int right = trees.get(j).x();
                    int bottom = y + (right - left);
                    if (hasTree(map, left, bottom) && hasTree(map, right, bottom)) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    @Override
    public int part2(List<String> map) {
        List<TreeCoord> trees = new ArrayList<>();
        for (int y = 0; y < map.size(); y++) {
            trees.addAll(treesInRow(map.get(y), y));
        }

        Set<Set<TreeCoord>> squares = new HashSet<>();
        for (int i = 0; i < trees.size(); i++) {
            TreeCoord start = trees.get(i);
            for (int j = i + 1; j < trees.size(); j++) {
                TreeCoord end = trees.get(j);
                int dx = end.x() - start.x();
                int dy = end.y() - start.y();
                if (dx == 0) {
                    continue;
                }

                TreeCoord third = new TreeCoord(end.x() - dy, end.y() + dx);
                TreeCoord fourth = new TreeCoord(start.x() - dy, start.y() + dx);
                if (hasTree(map, third.x(), third.y()) && hasTree(map, fourth.x(), fourth.y())) {
                    squares.add(Set.of(start, end, third, fourth));
                }
            }
        }
        return squares.size();
    }

    private List<TreeCoord> treesInRow(String row, int y) {
        List<TreeCoord> trees = new ArrayList<>();
        for (int x = 0; x < row.length(); x++) {
            if (row.charAt(x) == '#') {
                trees.add(new TreeCoord(x, y));
            }
        }
        return trees;
    }

    private boolean hasTree(List<String> map, int x, int y) {
        if (y < 0 || y >= map.size()) {
            return false;
        }
        String row = map.get(y);
        return x >= 0 && x < row.length() && row.charAt(x) == '#';
    }
}
