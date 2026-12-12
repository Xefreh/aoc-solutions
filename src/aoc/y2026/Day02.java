package aoc.y2026;

import java.util.List;

import aoc.Solution;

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
    }

    private final WaypointColor[] colors = WaypointColor.values();

    private int distanceTo(WaypointColor current, WaypointColor target) {
        var distance = (target.ordinal() - current.ordinal() + colors.length) % colors.length;
        return distance == 0 ? colors.length : distance;
    }

    private WaypointColor computeFarthest(WaypointColor current, int[] remaining) {
        WaypointColor farthest = null;
        var maxDistance = 0;
        for (var color : colors) {
            if (remaining[color.ordinal()] > 0) {
                var distance = distanceTo(current, color);
                if (distance > maxDistance) {
                    maxDistance = distance;
                    farthest = color;
                }
            }
        }
        return farthest;
    }

    private WaypointColor fromCode(char code) {
        for (var color : colors) {
            if (color.code == code) {
                return color;
            }
        }
        throw new IllegalArgumentException("Unknown waypoint code: " + code);
    }

    public int part1(List<String> input) {
        var waypoints = input.get(0).toCharArray();
        var totalDistance = 0;
        var curr = WaypointColor.RED;

        for (var waypoint : waypoints) {
            var next = fromCode(waypoint);
            totalDistance += distanceTo(curr, next);
            curr = next;
        }

        return totalDistance;
    }

    public int part2(List<String> input) {
        var remaining = countWaypoints(input.get(0));
        var totalDistance = 0;
        var curr = WaypointColor.RED;

        WaypointColor next;
        while ((next = computeFarthest(curr, remaining)) != null) {
            var target = next.ordinal();
            totalDistance += distanceTo(curr, next) + (remaining[target] - 1) * distanceTo(next, next);
            remaining[target] = 0;
            curr = next;
        }

        return totalDistance;
    }

    private int[] countWaypoints(String waypoints) {
        var counts = new int[colors.length];
        for (var waypoint : waypoints.toCharArray()) {
            counts[fromCode(waypoint).ordinal()]++;
        }
        return counts;
    }
}
