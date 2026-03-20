package com.freightlink.graph;

import lombok.*;

import java.util.List;


public class RouteResult {
    private List<String> path;
    private double totalDistance;
    private int estimatedDate;
    private double price;

    public RouteResult() {
    }

    public RouteResult(List<String> path, double totalDistance, int estimatedDate, double price) {
        this.path = path;
        this.totalDistance = totalDistance;
        this.estimatedDate = estimatedDate;
        this.price = price;
    }

    public List<String> getPath() {
        return path;
    }

    public void setPath(List<String> path) {
        this.path = path;
    }

    public double getTotalDistance() {
        return totalDistance;
    }

    public void setTotalDistance(double totalDistance) {
        this.totalDistance = totalDistance;
    }

    public int getEstimatedDate() {
        return estimatedDate;
    }

    public void setEstimatedDate(int estimatedDate) {
        this.estimatedDate = estimatedDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
