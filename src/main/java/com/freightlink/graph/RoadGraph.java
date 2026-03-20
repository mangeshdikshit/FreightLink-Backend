package com.freightlink.graph;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class RoadGraph implements CityGraph {

    private final Map<String, Map<String, Integer>> graph = new HashMap<>();

    public RoadGraph() {

        add("Mumbai", "Pune", 150);
        add("Mumbai", "Surat", 285);
        add("Mumbai", "Ahmedabad", 520);
        add("Mumbai", "Goa", 590);
        add("Pune", "Bangalore", 840);
        add("Pune", "Hyderabad", 560);
        add("Ahmedabad", "Jaipur", 680);
        add("Ahmedabad", "Delhi", 950);
        add("Jaipur", "Delhi", 280);
        add("Delhi", "Chandigarh", 250);
        add("Delhi", "Lucknow", 550);
        add("Delhi", "Kolkata", 1500);
        add("Lucknow", "Patna", 540);
        add("Patna", "Kolkata", 580);
        add("Kolkata", "Bhubaneswar", 440);
        add("Bhubaneswar", "Visakhapatnam", 440);
        add("Visakhapatnam", "Chennai", 780);
        add("Chennai", "Bangalore", 350);
        add("Bangalore", "Hyderabad", 570);
        add("Hyderabad", "Nagpur", 500);
        add("Nagpur", "Bhopal", 350);
        add("Bhopal", "Indore", 190);
        add("Indore", "Ahmedabad", 400);
        add("Goa", "Bangalore", 560);
        add("Chennai", "Trichy", 330);
        add("Trichy", "Madurai", 140);

    }

    private void add(String a, String b, int km) {
        graph.computeIfAbsent(a, k -> new HashMap<>()).put(b, km);
        graph.computeIfAbsent(b, k -> new HashMap<>()).put(a, km);
    }

    @Override
    public RouteResult findRoute(String from, String to) {
        return Dijkstra.calculate(graph, from, to, "ROAD");
    }

    @Override
    public String getMode() {
        return "ROAD";
    }

    @Override
    public List<String> getAllCities() {
        return graph.keySet().stream().sorted().toList();
    }
}

