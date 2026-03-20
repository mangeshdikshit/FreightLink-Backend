package com.freightlink.graph;

import java.util.*;

public class Dijkstra {
    public static RouteResult calculate(
            Map<String, Map<String, Integer>> graph,
            String source,
            String destination,
            String mode) {

        Map<String, Integer> distance = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        PriorityQueue<String> queue =
                new PriorityQueue<>(Comparator.comparingInt(distance::get));

        for (String city : graph.keySet()) {
            distance.put(city, Integer.MAX_VALUE);
        }

        distance.put(source, 0);
        queue.add(source);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            if (current.equals(destination)) break;

            for (var entry : graph.get(current).entrySet()) {

                String neighbor = entry.getKey();
                int weight = entry.getValue();

                int newDist = distance.get(current) + weight;

                if (newDist < distance.get(neighbor)) {
                    distance.put(neighbor, newDist);
                    previous.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }

        // Build path
        List<String> path = new ArrayList<>();
        String step = destination;

        while (step != null) {
            path.add(0, step);
            step = previous.get(step);
        }

        double totalKm = distance.get(destination);

        // Business formulas
        int days = estimateDays(totalKm, mode);
        double price = calculatePrice(totalKm, mode);

        return new RouteResult(path, totalKm, days, price);
    }

    private static int estimateDays(double km, String mode) {
        return switch (mode) {
            case "ROAD" -> (int)Math.ceil(km / 400);
            case "RAIL" -> (int)Math.ceil(km / 700);
            case "SEA"  -> (int)Math.ceil(km / 900);
            default -> 5;
        };
    }

    private static double calculatePrice(double km, String mode) {
        return switch (mode) {
            case "ROAD" -> km * 5;    // ₹5 per km
            case "RAIL" -> km * 3;    // ₹3 per km
            case "SEA"  -> km * 2;    // ₹2 per km
            default -> km * 4;
        };
    }
}
