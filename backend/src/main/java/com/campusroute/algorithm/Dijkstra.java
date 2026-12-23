package com.campusroute.algorithm;

import com.campusroute.model.*;
import java.util.*;

public class Dijkstra {

    public Route findShortestPath(
        Graph graph,
        String startId,
        String destinationId
    ) {

        // Memastikan graph tersedia
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null");
        }

        // Memeriksa lokasi awal dan tujuan
        if (graph.getNode(startId) == null ||
            graph.getNode(destinationId) == null) {
            throw new IllegalArgumentException("Node does not exist");
        }

        // Menyimpan jarak terpendek sementara
        Map<String, Double> distances = new HashMap<>();

        // Menyimpan lokasi sebelumnya
        Map<String, String> previous = new HashMap<>();

        // Priority Queue untuk memproses jarak terkecil
        PriorityQueue<QueueEntry> queue =
            new PriorityQueue<>(
                Comparator.comparingDouble(entry -> entry.distance)
            );

        // Jarak awal adalah 0
        distances.put(startId, 0.0);
        queue.offer(new QueueEntry(startId, 0.0));

        // Proses pencarian rute
        while (!queue.isEmpty()) {

            QueueEntry current = queue.poll();

            String currentId = current.nodeId;

            // Mengabaikan data jarak yang sudah tidak terbaru
            if (current.distance >
                distances.getOrDefault(currentId, Double.POSITIVE_INFINITY)) {
                continue;
            }

            // Jika tujuan sudah ditemukan, hentikan pencarian
            if (currentId.equals(destinationId)) {
                break;
            }

            // Mengambil seluruh tetangga lokasi saat ini
            for (Edge edge : graph.getNeighbors(currentId)) {

                String neighborId = edge.getDestinationId();
                double distance = edge.getDistanceMeters();

                if (distance < 0 || !Double.isFinite(distance)) {
                    throw new IllegalArgumentException(
                        "Invalid edge distance"
                    );
                }

                // Menghitung jarak baru
                double newDistance = current.distance + distance;

                // Membandingkan dengan jarak sebelumnya
                if (newDistance <
                    distances.getOrDefault(
                        neighborId,
                        Double.POSITIVE_INFINITY
                    )) {

                    distances.put(neighborId, newDistance);
                    previous.put(neighborId, currentId);

                    queue.offer(
                        new QueueEntry(neighborId, newDistance)
                    );
                }
            }
        }

        // Jika tujuan tidak dapat dijangkau
        if (!distances.containsKey(destinationId)) {
            return null;
        }

        // Menyusun kembali jalur yang ditemukan
        List<Node> path = new ArrayList<>();

        String currentId = destinationId;

        while (currentId != null) {

            path.add(graph.getNode(currentId));

            if (currentId.equals(startId)) {
                break;
            }

            currentId = previous.get(currentId);
        }

        // Membalik urutan agar dimulai dari titik awal
        Collections.reverse(path);

        // Mengembalikan hasil rute
        return new Route(path, distances.get(destinationId));
    }

    // Menyimpan informasi lokasi dan jarak sementara
    private static class QueueEntry {

        final String nodeId;
        final double distance;

        QueueEntry(String nodeId, double distance) {
            this.nodeId = nodeId;
            this.distance = distance;
        }
    }
}
