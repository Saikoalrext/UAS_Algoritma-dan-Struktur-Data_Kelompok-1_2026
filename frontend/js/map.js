// tampilan peta (Leaflet + OpenStreetMap)
const map = L.map("map").setView([-6.9310, 107.7175], 18);

L.tileLayer("https://tile.openstreetmap.org/{z}/{x}/{y}.png", {
    maxZoom: 19,
    attribution: '&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors',
    referrerPolicy: "strict-origin-when-cross-origin"
}).addTo(map);

const markers = {};                       
const routeLayer = L.layerGroup().addTo(map);

const toLatLng = (node) => [node.latitude, node.longitude];

function markerStyle(color, radius) {
    return { radius, color: "#fff", weight: 2, fillColor: color, fillOpacity: 1 };
}

function showBuildings(buildings, onClick) {
    buildings.forEach((b) => {
        markers[b.id] = L.circleMarker(toLatLng(b), markerStyle("#0f6b4f", 7))
            .bindTooltip(b.name)
            .on("click", () => onClick(b.id))
            .addTo(map);
    });
    map.fitBounds(buildings.map(toLatLng), { padding: [30, 30] });
}

// hijau = biasa, biru = asal, merah = tujuan
function highlight(fromId, toId) {
    Object.entries(markers).forEach(([id, marker]) => {
        const color = id === fromId ? "#1967d2" : id === toId ? "#d93025" : "#0f6b4f";
        marker.setStyle({ fillColor: color });
        marker.setRadius(id === fromId || id === toId ? 10 : 7);
        marker.bringToFront();
    });
}

function drawRoute(path) {
    clearRoute();
    const line = L.polyline(path.map(toLatLng), { color: "#f29900", weight: 6, opacity: .9 })
        .addTo(routeLayer);
    map.fitBounds(line.getBounds(), { padding: [60, 60], maxZoom: 19 });
    Object.values(markers).forEach((m) => m.bringToFront());
}

function clearRoute() {
    routeLayer.clearLayers();
}
