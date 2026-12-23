package com.campusroute.algorithm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import com.campusroute.model.Edge;
import com.campusroute.model.Graph;
import com.campusroute.model.Node;
import com.campusroute.model.Route;

// Algoritma Dijkstra: mencari rute terpendek dari satu titik ke titik lain
public class Dijkstra {

    // Isi antrian: id titik dan jarak sementara dari titik asal
    private static class QueueItem {
        String id;
        double distance;

        QueueItem(String id, double distance) {
            this.id = id;
            this.distance = distance;
        }
    }

    public static Route findShortestPath(Graph graph, String start, String end) {
        if (graph.getNode(start) == null || graph.getNode(end) == null) {
            throw new IllegalArgumentException("Titik asal atau tujuan tidak ditemukan");
        }

        Map<String, Double> distances = new HashMap<>();  // jarak terpendek sementara
        Map<String, String> previous = new HashMap<>();   // datang dari titik mana
        Set<String> visited = new HashSet<>();            // titik yang sudah final

        // antrian selalu mengeluarkan jarak paling kecil lebih dulu
        PriorityQueue<QueueItem> queue =
                new PriorityQueue<>((a, b) -> Double.compare(a.distance, b.distance));

        // 1. jarak ke titik asal = 0
        distances.put(start, 0.0);
        queue.add(new QueueItem(start, 0.0));

        while (!queue.isEmpty()) {
            // 2. ambil titik dengan jarak paling kecil
            String current = queue.poll().id;

            if (visited.contains(current)) {
                continue;   // data lama, lewati
            }
            visited.add(current);

            if (current.equals(end)) {
                break;      // tujuan sudah ketemu
            }

            // 3. periksa semua tetangga (relaksasi)
            for (Edge edge : graph.getNeighbors(current)) {
                String neighbor = edge.getDestinationId();
                double newDistance = distances.get(current) + edge.getDistanceMeters();

                if (newDistance < distances.getOrDefault(neighbor, Double.MAX_VALUE)) {
                    distances.put(neighbor, newDistance);
                    previous.put(neighbor, current);
                    queue.add(new QueueItem(neighbor, newDistance));
                }
            }
        }

        if (!distances.containsKey(end)) {
            return null;    // tidak ada jalan ke tujuan
        }

        // 4. susun rute: telusuri mundur dari tujuan ke asal, lalu dibalik
        List<Node> path = new ArrayList<>();
        for (String id = end; id != null; id = previous.get(id)) {
            path.add(graph.getNode(id));
        }
        Collections.reverse(path);

        return new Route(path, distances.get(end));
    }
}
