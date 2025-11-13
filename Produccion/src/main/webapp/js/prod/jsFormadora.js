
// Inicializar campos del formulario
function inicializarFormulario() {
    let equipoDatos = document.getElementById("FormadoraDatos");
    equipoDatos.innerHTML = '';

    for (let i = 1; i <= 8; i++) {
        const group = document.createElement('div');
        group.className = 'formularioDatos';
        group.innerHTML = `
                        <label>Línea ${i}</label>
                        <input type="text" placeholder="Largo" class="formInput" id="largo${i}">
                        <input type="text" placeholder="Ancho" class="formInput" id="ancho${i}">
                        <input type="text" placeholder="Alto" class="formInput" id="alto${i}">
                        <input type="text" placeholder="Peso" class="formInput" id="peso${i}">
                    `;
        equipoDatos.appendChild(group);
    }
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
        const transaction = db.transaction("formadora", "readwrite");
        const store = transaction.objectStore("formadora");
        store.add(datos);
        console.log("datos de Formadora guardados en IndexedDB");

        //enviar al servidor
        const payload = datos.datosLineas.map((linea, index) => ({
                usuario: datos.usuario,
                producto: datos.producto,
                fechaHora: datos.fechaHora,
                linea: index + 1,
                largo: parseInt(linea.largo),
                ancho: parseInt(linea.ancho),
                alto: parseInt(linea.alto),
                peso: parseInt(linea.peso)
            }));

        const protocol = window.location.protocol === 'https:' ? 'https:' : 'http:';
        const host = window.location.hostname;
        const port = window.location.protocol === 'https:' ? '' : ':8080';

        fetch(`${protocol}//${host}${port}/Produccion/SVformadora`, {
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
                    alert("Datos de Formadora enviados al servidor correctamente.");
                })
                .catch(error => {
                    console.error("Error enviando al servlet:", error);
                    alert("Error enviando los datos al servidor.");
                });
    };

    request.onerror = function () {
        console.error("Error al abrir IndexedDB");
        alert("No se pudo guardar en la base de datos.");
    };
}


// Guardar Formadora
async function guardarFormadora() {
    const usuario = JSON.parse(localStorage.getItem("usuario"));

    if (!usuario || !usuario.usuario) {
        alert("Debe iniciar sesión para guardar los datos.");
        return;
    }

    // 🔹 Mostrar el modal y esperar la selección del producto
    let producto;
    try {
        producto = await mostrarModalProducto();
    } catch (e) {
        console.log("Selección de producto cancelada");
        return; // Si el usuario cancela, detenemos la función
    }

    let fecha = new Date();
    let fechaHora = `${fecha.getFullYear()}-${String(fecha.getMonth() + 1).padStart(2, '0')}-${String(fecha.getDate()).padStart(2, '0')} ${String(fecha.getHours()).padStart(2, '0')}:${String(fecha.getMinutes()).padStart(2, '0')}:${String(fecha.getSeconds()).padStart(2, '0')}`;
    let datosLineas = [];

    for (let i = 1; i <= 8; i++) {
        let largo = document.getElementById(`largo${i}`).value.trim();
        let ancho = document.getElementById(`ancho${i}`).value.trim();
        let alto = document.getElementById(`alto${i}`).value.trim();
        let peso = document.getElementById(`peso${i}`).value.trim();

        if (!largo || !ancho || !alto || !peso) {
            alert(`Debe completar todos los campos para la línea ${i}`);
            return;
        }

        datosLineas.push({largo, ancho, alto, peso});
    }

    let datosGuardados = {
        usuario: usuario.usuario,
        producto: producto, // 🔹 Asignamos el producto seleccionado en el modal
        fechaHora: fechaHora,
        datosLineas
    };

    guardarEnIndexedDB(datosGuardados);

    // Limpiar campos
    for (let i = 1; i <= 8; i++) {
        document.getElementById(`largo${i}`).value = '';
        document.getElementById(`ancho${i}`).value = '';
        document.getElementById(`alto${i}`).value = '';
        document.getElementById(`peso${i}`).value = '';
    }
}


// Eventos
document.getElementById("GuardarFormadora").addEventListener("click", guardarFormadora);
document.addEventListener("DOMContentLoaded", inicializarFormulario);