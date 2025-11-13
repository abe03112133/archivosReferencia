let db;
const request = indexedDB.open("mechatermDB", 1);

request.onerror = function (event) {
    console.error("Error al abrir IndexedDB", event);
};

request.onsuccess = function (event) {
    db = event.target.result;
};

request.onupgradeneeded = function (event) {
    db = event.target.result;

    if (!db.objectStoreNames.contains("congelador")) {
        db.createObjectStore("congelador", {autoIncrement: true});
    }
    if (!db.objectStoreNames.contains("horno")) {
        db.createObjectStore("horno", {autoIncrement: true});
    }
    if (!db.objectStoreNames.contains("enfriador")) {
        db.createObjectStore("enfriador", {autoIncrement: true});
    }
    if (!db.objectStoreNames.contains("equipos")) {
        db.createObjectStore("equipos", {autoIncrement: true});
    }
};

function inicializarFormulario() {
    let equipoDatos = document.getElementById("CongeladorDatos");
    equipoDatos.innerHTML = '';
    for (let i = 1; i <= 8; i++) {
        const group = document.createElement('div');
        group.className = 'formularioDatos';
        group.innerHTML = `
                        <label>Línea ${i}</label>
                                            <input type="number" placeholder="Largo" class="formInput" id="largo${i}" min="140" max="170" step="1">
                                            <input type="number" placeholder="Ancho" class="formInput" id="ancho${i}" min="60" max="99" step="1">
                                            <input type="number" placeholder="Alto" class="formInput" id="alto${i}" min="50" max="70" step="1">
                                            <input type="number" placeholder="Peso" class="formInput" id="peso${i}" min="50" max="100" step="1">
                                            <input type="number" placeholder="Temp. Salida" class="formInput" id="tempSalida${i}" min="-20" max="0" step="1">
                    `;
        equipoDatos.appendChild(group);
    }
}

document.getElementById("GuardarCongelador").addEventListener("click", async function () {
    const usuario = JSON.parse(localStorage.getItem("usuario"));

    if (!usuario || !usuario.usuario) {
        alert("Debe iniciar sesión para guardar los datos.");
        return;
    }

    // 👉 Mostrar modal para elegir producto
    let producto;
    try {
        producto = await mostrarModalProducto();
    } catch {
        console.log("Selección cancelada por el usuario");
        return;
    }

    let datos = [];
    let fecha = new Date();
    let fechaHora = `${fecha.getFullYear()}-${String(fecha.getMonth() + 1).padStart(2, '0')}-${String(fecha.getDate()).padStart(2, '0')} ${String(fecha.getHours()).padStart(2, '0')}:${String(fecha.getMinutes()).padStart(2, '0')}:${String(fecha.getSeconds()).padStart(2, '0')}`;
    let camposVacios = false;

    for (let i = 1; i <= 8; i++) {
        let largo = document.getElementById(`largo${i}`).value.trim();
        let ancho = document.getElementById(`ancho${i}`).value.trim();
        let alto = document.getElementById(`alto${i}`).value.trim();
        let peso = document.getElementById(`peso${i}`).value.trim();
        let tempSalida = document.getElementById(`tempSalida${i}`).value.trim();

        if (!largo || !ancho || !alto || !peso || !tempSalida) {
            camposVacios = true;
            break;
        }

        datos.push({largo, ancho, alto, peso, tempSalida});
    }

    if (camposVacios) {
        alert("Por favor, complete todos los campos antes de guardar.");
        return;
    }

    let valores = [];
    datos.forEach(d => {
        valores.push(d.largo, d.ancho, d.alto, d.peso, d.tempSalida);
    });

    let datosGuardados = `${fechaHora}, ${usuario.usuario}, ${producto},${valores.join(", ")}`;

    let transaccion = db.transaction(["congelador"], "readwrite");
    let store = transaccion.objectStore("congelador");
    let requestAdd = store.add(datosGuardados);

    requestAdd.onsuccess = function () {
        console.log("IndexedDB guardado con éxito");

        const payload = {
            usuario: usuario.usuario,
            producto: producto,
            fechaHora: fechaHora,
            datos: datos
        };
        const protocol = window.location.protocol === 'https:' ? 'https:' : 'http:';
        const host = window.location.hostname;
        const port = window.location.protocol === 'https:' ? '' : ':8080';

        fetch(`${protocol}//${host}${port}/Produccion/SVcongelador`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(payload)
        })
        .then(response => {
            if (!response.ok) throw new Error("Error en la respuesta del servidor");
            return response.text();
        })
        .then(data => {
            console.log("Respuesta del servlet:", data);
            alert("Datos enviados al servidor correctamente.");
        })
        .catch(error => {
            console.error("Error enviando al servlet:", error);
            alert("Error enviando los datos al servidor.");
        });
    };

    requestAdd.onerror = function () {
        alert("Error al guardar los datos.");
    };

    for (let i = 1; i <= 8; i++) {
        document.getElementById(`largo${i}`).value = "";
        document.getElementById(`ancho${i}`).value = "";
        document.getElementById(`alto${i}`).value = "";
        document.getElementById(`peso${i}`).value = "";
        document.getElementById(`tempSalida${i}`).value = "";
    }
});

