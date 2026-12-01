package com.campusroute.model;

import java.util.*;

public class Graph{
    private final Map<String, List<Edge>> adjacencyList= new HashMap<>();

    public void addNode(Node node){
        if(nodes.containsKey(node.getId())){
            throw new IllegalArgumentException("Node already exist: "+ node.getId());
        }
        
        nodes.put(node.getId(), node);
        adjacencyList.put(node.getId(), new ArrayList<>());
    }

    public void addUndirectedEdge(String sourceId, String destinationId, double distanceMeters){
        addDirectedEdge(sourceId, destinationId, distanceMeters);
        addDirectedEdge(destinationId, sourceId, distanceMeters)
    }

    public void addDirectedEdge(String, sourceId, String destinationId, double distanceMeters){
        if(!nodes.containsKey(destinationId)){
            throw new IllegalArgumentException("Node does not exist");
        }
        Edge edge= new Edge(destinationId, distanceMeters);
        adjacencyList.get(sourceId).add(edge);
    }

    public Node getNode(String id){
        return nodes.get(id);
    }

    public List<edge> getNeighbors(String nodeId){
        return adjacencyList.getOrDefault(nodeId, Collections.emptyList());
    }
}