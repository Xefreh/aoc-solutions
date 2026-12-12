package aoc.y2026;

import aoc.Solution;
import java.util.List;

public class Day02 implements Solution {

    private enum WaypointColor {
        RED('r'),
        ORANGE('o'),
        YELLOW('y'),
        GREEN('g'),
        BLUE('b'),
        VIOLET('v');

        private final char code;

        private WaypointColor(char code) {
            this.code = code;
        }

        private int distanceTo(WaypointColor target) {
            var colorCount = values().length;
            var distance = (target.ordinal() - ordinal() + colorCount) % colorCount;
            return distance == 0 ? colorCount : distance;
        }

        private WaypointColor computeFarthest(int[] remaining) {
            WaypointColor farthest = null;
            var maxDistance = 0;
            for (var color : values()) {
                if (remaining[color.ordinal()] > 0) {
                    var distance = distanceTo(color);
                    if (distance > maxDistance) {
                        maxDistance = distance;
                        farthest = color;
                    }
                }
            }
            return farthest;
        }

        private static WaypointColor fromCode(char code) {
            for (var color : values()) {
                if (color.code == code) {
                    return color;
                }
            }
            throw new IllegalArgumentException("Unknown waypoint code: " + code);
        }
    }

    @Override
    public int part1(List<String> input) {
        var waypoints = input.get(0).toCharArray();
        var totalDistance = 0;
        var curr = WaypointColor.RED;

        for (var waypoint : waypoints) {
            var next = WaypointColor.fromCode(waypoint);
            totalDistance += curr.distanceTo(next);
            curr = next;
        }

        return totalDistance;
    }

    @Override
    public int part2(List<String> input) {
        var remaining = countWaypoints(input.get(0));
        var totalDistance = 0;
        var curr = WaypointColor.RED;

        WaypointColor next;
        while ((next = curr.computeFarthest(remaining)) != null) {
            var target = next.ordinal();
            totalDistance += curr.distanceTo(next) + (remaining[target] - 1) * next.distanceTo(next);
            remaining[target] = 0;
            curr = next;
        }

        return totalDistance;
    }

    private int[] countWaypoints(String waypoints) {
        var counts = new int[WaypointColor.values().length];
        for (var waypoint : waypoints.toCharArray()) {
            counts[WaypointColor.fromCode(waypoint).ordinal()]++;
        }
        return counts;
    }
}
