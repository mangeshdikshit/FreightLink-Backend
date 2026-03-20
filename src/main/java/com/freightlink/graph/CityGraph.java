package com.freightlink.graph;

import java.util.List;

public interface CityGraph {

    RouteResult findRoute(String from, String to);

    String getMode();

    List<String> getAllCities();
}
