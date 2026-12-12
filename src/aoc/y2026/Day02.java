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
            int colorCount = values().length;
            int distance = (target.ordinal() - ordinal() + colorCount) % colorCount;
            return distance == 0 ? colorCount : distance;
        }

        private WaypointColor computeFarthest(int[] remaining) {
            WaypointColor farthest = null;
            int maxDistance = 0;
            for (WaypointColor color : values()) {
                if (remaining[color.ordinal()] > 0) {
                    int distance = distanceTo(color);
                    if (distance > maxDistance) {
                        maxDistance = distance;
                        farthest = color;
                    }
                }
            }
            return farthest;
        }

        private static WaypointColor fromCode(char code) {
            for (WaypointColor color : values()) {
                if (color.code == code) {
                    return color;
                }
            }
            throw new IllegalArgumentException("Unknown waypoint code: " + code);
        }
    }

    @Override
    public int part1(List<String> input) {
        char[] waypoints = input.get(0).toCharArray();
        int totalDistance = 0;
        WaypointColor curr = WaypointColor.RED;

        for (char waypoint : waypoints) {
            WaypointColor next = WaypointColor.fromCode(waypoint);
            totalDistance += curr.distanceTo(next);
            curr = next;
        }

        return totalDistance;
    }

    @Override
    public int part2(List<String> input) {
        int[] remaining = countWaypoints(input.get(0));
        int totalDistance = 0;
        WaypointColor curr = WaypointColor.RED;

        WaypointColor next;
        while ((next = curr.computeFarthest(remaining)) != null) {
            int target = next.ordinal();
            totalDistance += curr.distanceTo(next) + (remaining[target] - 1) * next.distanceTo(next);
            remaining[target] = 0;
            curr = next;
        }

        return totalDistance;
    }

    private int[] countWaypoints(String waypoints) {
        int[] counts = new int[WaypointColor.values().length];
        for (char waypoint : waypoints.toCharArray()) {
            counts[WaypointColor.fromCode(waypoint).ordinal()]++;
        }
        return counts;
    }
}
