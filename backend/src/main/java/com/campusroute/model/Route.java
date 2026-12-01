package com.campusroute.model;

import java.util.List;

public class Route{
    private final List<Node> path;
    private final double totalDistanceMeters;

    public Route(List<Node> path, double totalDistanceMeters){
        this.path= List.copyOf(path);
        this.totalDistanceMeters= totalDistanceMeters;
    }

    public List<Node> getPath(){
        return path;
    }

    public double getTotalDistanceMeters(){
        return totalDistanceMeters;
    }
}