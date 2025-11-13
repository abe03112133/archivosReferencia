const protocol = window.location.protocol === 'https:' ? 'https:' : 'http:';
const host = window.location.hostname;
const port = window.location.protocol === 'https:' ? '' : ':8080';

fetch(`${protocol}//${host}${port}/Produccion/SVindex`)
    .then(res => res.json())
    .then(data => {
        mostrarTabla("tablaDivisoraContainer", data.divisora, ["linea", "peso"]);
        mostrarTabla("tablaFormadoraContainer", data.formadora, ["linea", "largo", "ancho", "alto", "peso"]);
        mostrarTabla("tablaHornoContainer", data.horno, ["linea", "largo", "ancho", "alto", "peso", "tempSalida"]);
        mostrarTabla("tablaEnfriadorContainer", data.enfriador, ["linea", "largo", "ancho", "alto", "peso", "tempSalida"]);
        mostrarTabla("tablaCongeladorContainer", data.congelador, ["linea", "largo", "ancho", "alto", "peso", "tempSalida"]);
    });

function mostrarTabla(containerId, dataList, columnas) {
    const container = document.getElementById(containerId);
    if (!dataList || dataList.length === 0) {
        container.innerHTML = "<p>No hay datos disponibles.</p>";
        return;
    }

    // Extraer primer registro
    const { producto, fechaHora, usuario } = dataList[0];
    const encabezado = `
        <ul class="mb-2 list-unstyled">
            <li><strong>Producto:</strong> ${producto || ""}</li>
            <li><strong>Fecha:</strong> ${formatFecha(fechaHora)}</li>
            <li><strong>Hora:</strong> ${formatHora(fechaHora)}</li>
            <li><strong>Usuario:</strong> ${usuario || ""}</li>
        </ul>
    `;

    // Crear encabezado de tabla dinámicamente
    let thead = "<tr>";
    columnas.forEach(col => {
        thead += `<th>${formatHeader(col)}</th>`;
    });
    thead += "</tr>";

    // Cuerpo de la tabla
    let tbody = "";
    dataList.forEach(item => {
        tbody += "<tr>";
        columnas.forEach(col => {
            if (col === "fechaHora") {
                tbody += `<td>${formatFecha(item[col])}</td>`;
            } else if (col === "hora") {
                tbody += `<td>${formatHora(item[col])}</td>`;
            } else {
                tbody += `<td>${item[col] ?? ""}</td>`;
            }
        });
        tbody += "</tr>";
    });

    const tabla = `
        <div style="overflow-x: auto;">
            ${encabezado}
            <table class="table table-bordered table-sm">
                <thead class="table-light">${thead}</thead>
                <tbody>${tbody}</tbody>
            </table>
        </div>
    `;
    container.innerHTML = tabla;
}

function formatHeader(key) {
    const headers = {
        producto: "Producto",
        fechaHora: "Fecha",
        linea: "Línea",
        largo: "Largo",
        ancho: "Ancho",
        alto: "Alto",
        peso: "Peso",
        tempSalida: "Temp. Salida",
        usuario: "Usuario"
    };
    return headers[key] || key;
}

// función simplificada: toma la parte de fecha del formato "YYYY-MM-DD HH:mm:ss"
function formatFecha(fechaHora) {
    if (!fechaHora) return "";
    const partes = fechaHora.split(' ');
    if (partes.length < 1) return "";
    const [anio, mes, dia] = partes[0].split('-');
    return `${dia}/${mes}/${anio}`;
}

// función simplificada: toma la parte de hora del formato "YYYY-MM-DD HH:mm:ss"
function formatHora(fechaHora) {
    if (!fechaHora) return "";
    const partes = fechaHora.split(' ');
    return partes[1] || "";
}


function descargarBackup() {
    const codigo = document.getElementById("codigoBackup").value;
    if (!codigo) {
        alert("Debe ingresar la bd.");
        return;
    }

    // Abrir descarga con código como parámetro
    window.location.href = `/Produccion/SVbackup?codigo=${encodeURIComponent(codigo)}`;
}
