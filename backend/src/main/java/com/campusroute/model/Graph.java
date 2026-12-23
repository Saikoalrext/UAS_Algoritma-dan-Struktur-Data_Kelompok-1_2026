
package com.campusroute.model;

import java.util.*;

public class Graph {

    private final Map<String, Node> nodes = new HashMap<>();
    private final Map<String, List<Edge>> adjacencyList = new HashMap<>();

    // Menambahkan node ke dalam graph
    public void addNode(Node node) {
        if (nodes.containsKey(node.getId())) {
            throw new IllegalArgumentException(
                "Node already exists: " + node.getId()
            );
        }

        nodes.put(node.getId(), node);
        adjacencyList.put(node.getId(), new ArrayList<>());
    }

    // Menambahkan hubungan dua arah
    public void addUndirectedEdge(
        String sourceId,
        String destinationId,
        double distanceMeters
    ) {
        addDirectedEdge(sourceId, destinationId, distanceMeters);
        addDirectedEdge(destinationId, sourceId, distanceMeters);
    }

    // Menambahkan hubungan satu arah
    public void addDirectedEdge(
        String sourceId,
        String destinationId,
        double distanceMeters
    ) {
        if (!nodes.containsKey(sourceId) ||
            !nodes.containsKey(destinationId)) {
            throw new IllegalArgumentException("Node does not exist");
        }

        if (distanceMeters < 0 || !Double.isFinite(distanceMeters)) {
            throw new IllegalArgumentException("Invalid distance");
        }

        Edge edge = new Edge(destinationId, distanceMeters);
        adjacencyList.get(sourceId).add(edge);
    }

    // Mengambil node berdasarkan ID
    public Node getNode(String id) {
        return nodes.get(id);
    }

    // Mengambil daftar tetangga dari suatu node
    public List<Edge> getNeighbors(String nodeId) {
        return adjacencyList.getOrDefault(
            nodeId,
            Collections.emptyList()
        );
    }

    public Collection<Node> getNodes(){
        return Collections.unmodifiableCollection(nodes.values());
    }
}
