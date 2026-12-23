// Komunikasi dengan backend Spring Boot
const API_URL = "http://localhost:8080/api";

async function request(path) {
    let response;
    try {
        response = await fetch(API_URL + path);
    } catch (error) {
        throw new Error("Server tidak bisa dihubungi. Pastikan backend sudah jalan.");
    }

    const data = await response.json();
    if (!response.ok) {
        throw new Error(data.error || "Terjadi kesalahan pada server");
    }
    return data;
}

function getBuildings() {
    return request("/buildings");
}

function getRoute(from, to) {
    return request(`/route?from=${encodeURIComponent(from)}&to=${encodeURIComponent(to)}`);
}
