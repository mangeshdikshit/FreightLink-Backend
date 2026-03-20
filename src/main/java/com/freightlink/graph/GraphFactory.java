package com.freightlink.graph;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class GraphFactory {

    @Autowired RoadGraph road;
    @Autowired RailGraph rail;
    @Autowired SeaGraph sea;

    public CityGraph get(String mode) {
        return switch(mode.toUpperCase()) {
            case "ROAD" -> road;
            case "RAIL" -> rail;
            case "SEA"  -> sea;
            default -> throw new RuntimeException("Invalid mode");
        };
    }
}
