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
        var count = 0;
        for (var y = 0; y < map.size(); y++) {
            var trees = treesInRow(map.get(y), y);
            for (var i = 0; i < trees.size(); i++) {
                var left = trees.get(i).x();
                for (var j = i + 1; j < trees.size(); j++) {
                    var right = trees.get(j).x();
                    var bottom = y + (right - left);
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
        var trees = new ArrayList<TreeCoord>();
        for (var y = 0; y < map.size(); y++) {
            trees.addAll(treesInRow(map.get(y), y));
        }

        var squares = new HashSet<Set<TreeCoord>>();
        for (var i = 0; i < trees.size(); i++) {
            var start = trees.get(i);
            for (var j = i + 1; j < trees.size(); j++) {
                var end = trees.get(j);
                var dx = end.x() - start.x();
                var dy = end.y() - start.y();
                if (dx == 0) {
                    continue;
                }

                var third = new TreeCoord(end.x() - dy, end.y() + dx);
                var fourth = new TreeCoord(start.x() - dy, start.y() + dx);
                if (hasTree(map, third.x(), third.y()) && hasTree(map, fourth.x(), fourth.y())) {
                    squares.add(Set.of(start, end, third, fourth));
                }
            }
        }
        return squares.size();
    }

    private List<TreeCoord> treesInRow(String row, int y) {
        var trees = new ArrayList<TreeCoord>();
        for (var x = 0; x < row.length(); x++) {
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
        var row = map.get(y);
        return x >= 0 && x < row.length() && row.charAt(x) == '#';
    }
}
