package day02;

import helpers.FileHelper;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Main {
    private static final Map<String, Integer> pattern = Map.of(
            "r", 6,
            "o", 1,
            "y", 2,
            "g", 3,
            "b", 4,
            "v", 5
    );

    private static long walkWaypoints(List<String> waypoints) {
        long totalDistance = 0L;
        int current = pattern.get("r"); // starting position for each walkthrough
        for (String waypoint : waypoints) {
            int target =  pattern.get(waypoint);

            if (target == current) {
                totalDistance += 6L;
            } else if (target > current) {
                totalDistance += target - current;
            } else {
                totalDistance += (6 - current) + target;
            }

            current = target;
        }

        return totalDistance;
    }

    static void main() {
        List<String> waypoints = List.of(FileHelper.loadInput(2, false).getFirst().split(""));

        System.out.printf("Part 1: %d%n", walkWaypoints(waypoints));

        List<String> sortedWaypoints = waypoints.stream()
                .sorted(Comparator.comparing(pattern::get, Comparator.reverseOrder()))
                .toList();

        System.out.printf("Part 2: %d%n", walkWaypoints(sortedWaypoints));
    }
}
