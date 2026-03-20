package com.freightlink.dto.reports;

public class ReportResponseDto {
    private long totalShipment;
    private long road;
    private long rail;
    private long sea;


    private double revenue;
    private double cost;
    private double profit;

    public ReportResponseDto() {
    }

    public ReportResponseDto(long totalShipment, long road, long rail, long sea, double revenue, double cost, double profit) {
        this.totalShipment = totalShipment;
        this.road = road;
        this.rail = rail;
        this.sea = sea;
        this.revenue = revenue;
        this.cost = cost;
        this.profit = profit;
    }

    public long getTotalShipment() {
        return totalShipment;
    }

    public void setTotalShipment(long totalShipment) {
        this.totalShipment = totalShipment;
    }

    public long getRoad() {
        return road;
    }

    public void setRoad(long road) {
        this.road = road;
    }

    public long getRail() {
        return rail;
    }

    public void setRail(long rail) {
        this.rail = rail;
    }

    public long getSea() {
        return sea;
    }

    public void setSea(long sea) {
        this.sea = sea;
    }

    public double getRevenue() {
        return revenue;
    }

    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getProfit() {
        return profit;
    }

    public void setProfit(double profit) {
        this.profit = profit;
    }
}
