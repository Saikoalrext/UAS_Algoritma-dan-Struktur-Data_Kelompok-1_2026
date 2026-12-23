package com.campusroute.controller;

import com.campusroute.model.Node;
import com.campusroute.model.Route;
import com.campusroute.service.RouteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

// Menerima permintaan dari website
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // agar frontend boleh mengakses API ini
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    // GET /api/buildings
    @GetMapping("/buildings")
    public List<Node> getBuildings() {
        return routeService.getBuildings();
    }

    // GET /api/route?from=G01&to=G25
    @GetMapping("/route")
    public ResponseEntity<?> getRoute(@RequestParam("from") String from,
                                      @RequestParam("to") String to) {
        try {
            Route route = routeService.findRoute(from, to);
            if (route == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Rute tidak ditemukan"));
            }
            return ResponseEntity.ok(route);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
