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
        int distance = (target.ordinal() - current.ordinal() + colors.length) % colors.length;
        return distance == 0 ? colors.length : distance;
    }

    private WaypointColor computeFarthest(WaypointColor current, int[] remaining) {
        WaypointColor farthest = null;
        int maxDistance = 0;
        for (WaypointColor color : colors) {
            if (remaining[color.ordinal()] > 0) {
                int distance = distanceTo(current, color);
                if (distance > maxDistance) {
                    maxDistance = distance;
                    farthest = color;
                }
            }
        }
        return farthest;
    }

    private WaypointColor fromCode(char code) {
        for (WaypointColor color : colors) {
            if (color.code == code) {
                return color;
            }
        }
        throw new IllegalArgumentException("Unknown waypoint code: " + code);
    }

    public int part1(List<String> input) {
        char[] waypoints = input.get(0).toCharArray();
        int totalDistance = 0;
        WaypointColor curr = WaypointColor.RED;

        for (char waypoint : waypoints) {
            WaypointColor next = fromCode(waypoint);
            totalDistance += distanceTo(curr, next);
            curr = next;
        }

        return totalDistance;
    }

    public int part2(List<String> input) {
        int[] remaining = countWaypoints(input.get(0));
        int totalDistance = 0;
        WaypointColor curr = WaypointColor.RED;

        WaypointColor next;
        while ((next = computeFarthest(curr, remaining)) != null) {
            int target = next.ordinal();
            totalDistance += distanceTo(curr, next) + (remaining[target] - 1) * distanceTo(next, next);
            remaining[target] = 0;
            curr = next;
        }

        return totalDistance;
    }

    private int[] countWaypoints(String waypoints) {
        int[] counts = new int[colors.length];
        for (char waypoint : waypoints.toCharArray()) {
            counts[fromCode(waypoint).ordinal()]++;
        }
        return counts;
    }
}
