package com.freightlink.graph;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class RailGraph implements CityGraph {

    private final Map<String, Map<String, Integer>> graph = new HashMap<>();

    public RailGraph() {

        add("Mumbai", "Surat", 265);
        add("Surat", "Vadodara", 130);
        add("Vadodara", "Ahmedabad", 100);
        add("Mumbai", "Pune", 160);
        add("Pune", "Solapur", 250);
        add("Solapur", "Hyderabad", 310);
        add("Hyderabad", "Vijayawada", 270);
        add("Vijayawada", "Chennai", 430);
        add("Delhi", "Agra", 195);
        add("Agra", "Kanpur", 280);
        add("Kanpur", "Prayagraj", 200);
        add("Prayagraj", "Patna", 350);
        add("Patna", "Kolkata", 530);
        add("Delhi", "Jaipur", 305);
        add("Jaipur", "Ajmer", 135);
        add("Ajmer", "Ahmedabad", 490);
        add("Bangalore", "Chennai", 360);
        add("Bangalore", "Coimbatore", 380);

    }

    private void add(String a, String b, int km) {
        graph.computeIfAbsent(a, k -> new HashMap<>()).put(b, km);
        graph.computeIfAbsent(b, k -> new HashMap<>()).put(a, km);
    }

    @Override
    public RouteResult findRoute(String from, String to) {
        return Dijkstra.calculate(graph, from, to, "RAIL");
    }

    @Override
    public String getMode() {
        return "RAIL";
    }

    @Override
    public List<String> getAllCities() {
        return graph.keySet().stream().sorted().toList();
    }

}

