
package com.campusroute.algorithm;

import com.campusroute.model.*;
import java.util.List;
public class DijkstraTest {

    public static void main(String[] args) {

        // 1. Membuat graph
        Graph graph = new Graph();

        // 2. Menambahkan lokasi
        graph.addNode(new Node("A", "Lokasi A", 0, 0));
        graph.addNode(new Node("B", "Lokasi B", 0, 0));
        graph.addNode(new Node("C", "Lokasi C", 0, 0));
        graph.addNode(new Node("D", "Lokasi D", 0, 0));
        graph.addNode(new Node("E", "Lokasi E", 0, 0));

        // 3. Menambahkan hubungan dan jarak antarlokasi
        graph.addUndirectedEdge("A", "B", 4000);
        graph.addUndirectedEdge("B", "C", 3000);
        graph.addUndirectedEdge("A", "D", 5000);
        graph.addUndirectedEdge("D", "C", 4000);
        graph.addUndirectedEdge("A", "C", 10000);

        // 4. Menjalankan algoritma Dijkstra
        Dijkstra dijkstra = new Dijkstra();

        Route result = dijkstra.findShortestPath(
            graph, "A", "C"
        );

        // 5. Menampilkan hasil
        if (result != null) {

            System.out.println("Rute terpendek:");

            for (Node node : result.getPath()) {
                System.out.print(node.getId() + " ");
            }

            System.out.println();

            System.out.println(
                "Total jarak: "
                + result.getTotalDistanceMeters()
                + " meter"
            );

            // 6. Memeriksa hasil pengujian
            if (result.getTotalDistanceMeters() == 7000) {
                System.out.println("PENGUJIAN BERHASIL!");
            } else {
                System.out.println("PENGUJIAN GAGAL!");
            }

        } else {
            System.out.println("Rute tidak ditemukan.");
        }

        // 7. Menguji lokasi yang tidak terhubung
Route unreachableResult = dijkstra.findShortestPath(
    graph, "A", "E"
);

if (unreachableResult == null) {
    System.out.println("PENGUJIAN LOKASI TIDAK TERHUBUNG BERHASIL!");
} else {
    System.out.println("PENGUJIAN LOKASI TIDAK TERHUBUNG GAGAL!");
}
    }
}
