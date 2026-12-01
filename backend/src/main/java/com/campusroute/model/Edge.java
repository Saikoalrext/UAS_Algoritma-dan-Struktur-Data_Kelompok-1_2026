package com.campusroute.model;

public class Edge{
    private String destinationId;
    private double distanceMeters;

    public Edge(String destinationId, double distanceMeters){
        this.destinationId= destinationId;
        this.distanceMeters= distanceMeters;
    }
    
    public String getDestinationId(){
        return destinationId;
    }

    public double getDistanceMeters(){
        return distanceMeters;
    }
}