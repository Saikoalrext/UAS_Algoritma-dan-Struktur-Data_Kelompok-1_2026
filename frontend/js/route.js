// Mengatur form, hasil pencarian, dan klik pada peta
const form = document.getElementById("route-form");
const fromSelect = document.getElementById("from");
const toSelect = document.getElementById("to");
const searchButton = document.getElementById("search");
const message = document.getElementById("message");
const result = document.getElementById("result");

const WALKING_SPEED = 80; // meter per menit
let requestId = 0;        // untuk mengabaikan jawaban yang sudah lama

function setMessage(text, isError = false) {
    message.textContent = text;
    message.classList.toggle("error", isError);
}

// dipanggil setiap pilihan asal/tujuan berubah
function selectionChanged() {
    requestId++;
    clearRoute();
    result.hidden = true;
    highlight(fromSelect.value, toSelect.value);
    searchButton.disabled = !fromSelect.value || !toSelect.value;
    setMessage(searchButton.disabled
        ? "Pilih gedung dari daftar atau klik titik di peta."
        : "Klik Cari Rute.");
}

// klik pertama = asal, klik kedua = tujuan, klik ketiga = mulai ulang
function pickFromMap(id) {
    if (!fromSelect.value) {
        fromSelect.value = id;
    } else if (!toSelect.value) {
        toSelect.value = id;
    } else {
        fromSelect.value = id;
        toSelect.value = "";
    }
    selectionChanged();
}

function showResult(route) {
    const minutes = Math.max(1, Math.ceil(route.totalDistance / WALKING_SPEED));
    document.getElementById("distance").textContent = `${Math.round(route.totalDistance)} m`;
    document.getElementById("duration").textContent = `± ${minutes} menit`;

    const items = route.path.filter((node) => node.building).map((node) => {
        const li = document.createElement("li");
        li.textContent = node.name;
        return li;
    });
    document.getElementById("steps").replaceChildren(...items);
    result.hidden = false;
}

form.addEventListener("submit", async (event) => {
    event.preventDefault();
    if (fromSelect.value === toSelect.value) {
        setMessage("Gedung asal dan tujuan tidak boleh sama.", true);
        return;
    }

    const current = ++requestId;
    setMessage("Mencari rute...");
    try {
        const route = await getRoute(fromSelect.value, toSelect.value);
        if (current !== requestId) return;
        drawRoute(route.path);
        showResult(route);
        setMessage("Rute ditemukan.");
    } catch (error) {
        if (current === requestId) setMessage(error.message, true);
    }
});

fromSelect.addEventListener("change", selectionChanged);
toSelect.addEventListener("change", selectionChanged);

document.getElementById("swap").addEventListener("click", () => {
    [fromSelect.value, toSelect.value] = [toSelect.value, fromSelect.value];
    selectionChanged();
});

document.getElementById("reset").addEventListener("click", () => {
    fromSelect.value = "";
    toSelect.value = "";
    selectionChanged();
});

// saat halaman dibuka: ambil daftar gedung dari backend
async function start() {
    try {
        const buildings = await getBuildings();
        [fromSelect, toSelect].forEach((select) => {
            select.add(new Option("Pilih gedung", ""));
            [...buildings]
                .sort((a, b) => a.name.localeCompare(b.name))
                .forEach((b) => select.add(new Option(b.name, b.id)));
        });
        showBuildings(buildings, pickFromMap);
        selectionChanged();
    } catch (error) {
        setMessage(error.message, true);
    }
}

start();
