package com.campusroute.service;

import com.campusroute.algorithm.Dijkstra;
import com.campusroute.model.Graph;
import com.campusroute.model.Node;
import com.campusroute.model.Route;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.List;

// Penghubung antara data, algoritma, dan controller
@Service
public class RouteService {

    // bentuk isi campus.json
    record NodeData(String id, String name, double latitude, double longitude) {}
    record EdgeData(String from, String to) {}
    record CampusData(List<NodeData> nodes, List<EdgeData> edges) {}

    private final Graph graph = new Graph();

    // dijalankan sekali saat server menyala
    public RouteService(ObjectMapper mapper) {
        CampusData data = mapper.readValue(findDataFile(), CampusData.class);

        for (NodeData n : data.nodes()) {
            graph.addNode(new Node(n.id(), n.name(), n.latitude(), n.longitude()));
        }
        for (EdgeData e : data.edges()) {
            graph.addEdge(e.from(), e.to());
        }
    }

    // bisa dijalankan dari folder backend/ atau dari folder utama proyek
    private File findDataFile() {
        for (String path : new String[] {"../data/campus.json", "data/campus.json"}) {
            File file = new File(path);
            if (file.isFile()) {
                return file;
            }
        }
        throw new IllegalStateException("File data/campus.json tidak ditemukan");
    }

    // hanya titik yang punya nama (gedung)
    public List<Node> getBuildings() {
        return graph.getNodes().stream().filter(Node::isBuilding).toList();
    }

    public Route findRoute(String from, String to) {
        return Dijkstra.findShortestPath(graph, from, to);
    }
}
