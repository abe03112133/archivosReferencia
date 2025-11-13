
function inicializarFormulario() {
    let equipoDatos = document.getElementById("DivisoraDatos");
    equipoDatos.innerHTML = '';
    const columna1 = document.createElement('div');
    columna1.className = 'col2';
    const columna2 = document.createElement('div');
    columna2.className = 'col2';
    for (let i = 1; i <= 8; i++) {
        const group = document.createElement('div');
        group.className = 'formularioDatos';
        group.innerHTML = `
                    <label>Línea ${i}</label>
                    <input type="text" placeholder="Peso" class="formInput" id="peso${i}">
                `;
        if (i <= 4) {
            columna1.appendChild(group);
        } else {
            columna2.appendChild(group);
        }
    }

    let columna2Container = document.querySelector(".columna2");
    columna2Container.innerHTML = '';
    columna2Container.appendChild(columna1);
    columna2Container.appendChild(columna2);
}

function guardarEnIndexedDB(datos) {
    const request = indexedDB.open("konigDB", 1);
    request.onupgradeneeded = function (event) {
        const db = event.target.result;
        if (!db.objectStoreNames.contains("divisora")) {
            db.createObjectStore("divisora", {autoIncrement: true});
        }
        if (!db.objectStoreNames.contains("formadora")) {
            db.createObjectStore("formadora", {autoIncrement: true});
        }
    };
    request.onsuccess = function (event) {
        const db = event.target.result;
        const transaction = db.transaction("divisora", "readwrite");
        const store = transaction.objectStore("divisora");
        store.add(datos);
        console.log("IndexedDB guardado con éxito");
        // Construir un array de registros
        const payload = datos.datosLineas.map((peso, index) => ({
                usuario: datos.usuario,
                producto: datos.producto,
                fechaHora: datos.fechaHora,
                linea: index + 1,
                peso: parseInt(peso), // Convertir a número

                // Datos de Edificio
                edificioTemp: parseInt(datos.edificioTemp),
                edificioHum: parseInt(datos.edificioHum),
                reposadorTemp: parseInt(datos.reposadroTemp),
                reposadorHum: parseInt(datos.reposadorHum)
            }
            ));
        const protocol = window.location.protocol === 'https:' ? 'https:' : 'http:';
        const host = window.location.hostname;
        const port = window.location.protocol === 'https:' ? '' : ':8080';

        fetch(`${protocol}//${host}${port}/Produccion/SVdivisora`, {
            method: "POST",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(payload)
        })
                .then(response => {
                    if (!response.ok)
                        throw new Error("Error en la respuesta del servidor");
                    return response.text();
                })
                .then(data => {
                    console.log("Respuesta del servlet:", data);
                    alert("Todos los datos enviados al servidor correctamente.");
                })
                .catch(error => {
                    console.error("Error enviando al servlet:", error);
                    alert("Error enviando los datos al servidor.");
                });
        alert("Datos enviados al servidor correctamente.");
    };
    request.onerror = function () {
        console.error("Error al abrir IndexedDB");
        alert("No se pudo guardar en la base de datos.");
    }
    ;
}
;

async function guardarDivisora() {
    const usuario = JSON.parse(localStorage.getItem("usuario"));
    if (!usuario || !usuario.usuario) {
        alert("Debe iniciar sesión para guardar los datos.");
        return;
    }

    // 🔹 Esperar a que el usuario elija un producto del modal
    let producto;
    try {
        producto = await mostrarModalProducto();
    } catch (e) {
        console.log("Selección de producto cancelada");
        return; // Detener si el usuario cancela
    }

    let fecha = new Date();
    let fechaHora = `${fecha.getFullYear()}-${String(fecha.getMonth() + 1).padStart(2, '0')}-${String(fecha.getDate()).padStart(2, '0')} ${String(fecha.getHours()).padStart(2, '0')}:${String(fecha.getMinutes()).padStart(2, '0')}:${String(fecha.getSeconds()).padStart(2, '0')}`;

    let edificioTemp = document.getElementById("edificioTemp").value.trim();
    let edificioHum = document.getElementById("edificioHum").value.trim();
    let reposadroTemp = document.getElementById("reposadroTemp").value.trim();
    let reposadorHum = document.getElementById("reposadorHum").value.trim();

    if (!edificioTemp || !edificioHum || !reposadroTemp || !reposadorHum) {
        alert("Todos los campos generales deben estar llenos.");
        return;
    }

    let datosLineas = [];
    for (let i = 1; i <= 8; i++) {
        let peso = document.getElementById(`peso${i}`).value.trim();
        if (!peso) {
            alert(`Debe completar el peso de la línea ${i}`);
            return;
        }
        datosLineas.push(peso);
    }

    let datosGuardados = {
        usuario: usuario.usuario,
        producto: producto, // 🔹 Valor seleccionado del modal
        fechaHora: fechaHora,
        edificioTemp,
        edificioHum,
        reposadroTemp,
        reposadorHum,
        datosLineas
    };

    guardarEnIndexedDB(datosGuardados);

    // Limpieza de campos
    for (let i = 1; i <= 8; i++) {
        document.getElementById(`peso${i}`).value = '';
    }
}


document.getElementById("GuardarDivisora").addEventListener("click", guardarDivisora);
