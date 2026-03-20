package com.freightlink.graph;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Component
public class SeaGraph implements CityGraph {

    private final Map<String, Map<String, Integer>> graph = new HashMap<>();

    public SeaGraph() {
        add("Mumbai Port", "Goa Port", 430);
        add("Goa Port", "Mangalore Port", 300);
        add("Mangalore Port", "Kochi Port", 420);
        add("Kochi Port", "Tuticorin Port", 260);
        add("Tuticorin Port", "Chennai Port", 600);
        add("Chennai Port", "Visakhapatnam Port", 620);
        add("Visakhapatnam Port", "Paradip Port", 480);
        add("Paradip Port", "Kolkata Port", 360);
        add("Mumbai Port", "Kandla Port", 560);
    }

    private void add(String a, String b, int km) {
        graph.computeIfAbsent(a, k -> new HashMap<>()).put(b, km);
        graph.computeIfAbsent(b, k -> new HashMap<>()).put(a, km);
    }

    @Override
    public RouteResult findRoute(String from, String to) {
        return Dijkstra.calculate(graph, from, to, "SEA");
    }

    @Override
    public String getMode() {
        return "SEA";
    }

    @Override
    public List<String> getAllCities() {
        return graph.keySet().stream().sorted().toList();
    }

}


