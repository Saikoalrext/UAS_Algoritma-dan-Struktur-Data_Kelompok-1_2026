package com.campusroute.util;

import com.campusroute.model.Node;

// Menghitung jarak dua koordinat dengan rumus Haversine
public class DistanceCalculator {
    private static final double EARTH_RADIUS = 6371000; // jari-jari bumi (meter)

    public static double calculate(Node a, Node b) {
        double lat1 = Math.toRadians(a.getLatitude());
        double lat2 = Math.toRadians(b.getLatitude());
        double dLat = lat2 - lat1;
        double dLon = Math.toRadians(b.getLongitude() - a.getLongitude());

        double h = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                 + Math.cos(lat1) * Math.cos(lat2)
                 * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        return 2 * EARTH_RADIUS * Math.asin(Math.sqrt(h));
    }
}
