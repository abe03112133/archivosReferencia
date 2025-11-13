let datosOriginales = [];
let paginaActual = 1;
const filasPorPagina = 20;
const NUM_LINEAS = 8;
const CAMPOS = ['peso'];

// ================= CARGA DE DATOS =================
const protocol = window.location.protocol === 'https:' ? 'https:' : 'http:';
const host = window.location.hostname;
const port = window.location.protocol === 'https:' ? '' : ':8080';

fetch(`${protocol}//${host}${port}/Produccion/SVdivisora`)
        .then(response => response.json())
        .then(data => {
            // Ordenar por fechaHora descendente
            data.sort((a, b) => new Date(b.fechaHora) - new Date(a.fechaHora));
            datosOriginales = data;
            crearEncabezado();
            mostrarPagina(1, datosOriginales);
        })
        .catch(error => {
            console.error('Error al obtener datos', error);
        });

// ================= ENCABEZADO =================
function crearEncabezado() {
    const thead = document.getElementById('tablaDivisora').querySelector('thead');
    thead.innerHTML = '';

    const fila1 = document.createElement('tr');
    fila1.innerHTML = `
                    <th rowspan="2">Producto</th>
                    <th rowspan="2">Fecha</th>
                    <th rowspan="2">Hora</th>
                    <th rowspan="2">Usuario</th>
                `;
    for (let i = 1; i <= NUM_LINEAS; i++) {
        fila1.innerHTML += `<th colspan="${CAMPOS.length}">Línea ${i}</th>`;
    }

    const fila2 = document.createElement('tr');
    for (let i = 0; i < NUM_LINEAS; i++) {
        CAMPOS.forEach(campo => {
            fila2.innerHTML += `<th>${campo}</th>`;
        });
    }

    thead.appendChild(fila1);
    thead.appendChild(fila2);
}
// ================= PAGINACIÓN =================
function mostrarPagina(pagina, data = datosOriginales) {
    const tabla = document.getElementById('tablaDivisora').querySelector('tbody');
    tabla.innerHTML = "";

    // 1. Agrupar por producto + fechaHora + usuario
    const grupos = {};
    data.forEach(item => {
        const clave = `${item.producto}_${item.fechaHora}_${item.usuario}`;
        if (!grupos[clave]) {
            grupos[clave] = {
                producto: item.producto,
                fechaHora: item.fechaHora,
                usuario: item.usuario,
                lineas: {}
            };
        }
        grupos[clave].lineas[item.linea] = {peso: item.peso};
    });

    const listaGrupos = Object.values(grupos);

    // 2. Cortar en bloques de 25 grupos
    const inicio = (pagina - 1) * filasPorPagina;
    const fin = inicio + filasPorPagina;
    const paginaGrupos = listaGrupos.slice(inicio, fin);

    // 3. Crear filas
    paginaGrupos.forEach(grupo => {
        const [fecha, hora] = grupo.fechaHora.split(/[\s,]+/);
        const fila = document.createElement('tr');

        fila.innerHTML = `
                        <td>${grupo.producto}</td>
                        <td>${fecha}</td>
                        <td>${hora}</td>
                        <td>${grupo.usuario}</td>
                    `;

        // Datos de líneas 1 a 8
        for (let i = 1; i <= NUM_LINEAS; i++) {
            const datos = grupo.lineas[i] || {};
            CAMPOS.forEach(campo => {
                fila.innerHTML += `<td>${datos[campo] ?? ''}</td>`;
            });
        }

        tabla.appendChild(fila);
    });

    // 4. Construir botones de paginación
    construirPaginacion(listaGrupos.length, data);
}

function construirPaginacion(totalRegistros, data) {
    const contenedor = document.getElementById("paginacion");
    contenedor.innerHTML = "";

    const totalPaginas = Math.ceil(totalRegistros / filasPorPagina);
    if (totalPaginas <= 1)
        return; // no hace falta paginar

    // Botón anterior
    const btnPrev = document.createElement("button");
    btnPrev.textContent = "<";
    btnPrev.className = "btn btn-secondary mx-1";
    btnPrev.disabled = paginaActual === 1;
    btnPrev.onclick = () => {
        paginaActual--;
        mostrarPagina(paginaActual, data);
    };
    contenedor.appendChild(btnPrev);

    // Indicador de página
    const btnInfo = document.createElement("button");
    btnInfo.textContent = `Página ${paginaActual} de ${totalPaginas}`;
    btnInfo.className = "btn btn-light mx-1";
    btnInfo.disabled = true; // solo informativo
    contenedor.appendChild(btnInfo);

    // Botón siguiente
    const btnNext = document.createElement("button");
    btnNext.textContent = ">";
    btnNext.className = "btn btn-secondary mx-1";
    btnNext.disabled = paginaActual === totalPaginas;
    btnNext.onclick = () => {
        paginaActual++;
        mostrarPagina(paginaActual, data);
    };
    contenedor.appendChild(btnNext);
}


function crearBotonPagina(num, contenedor, data) {
    const btn = document.createElement("button");
    btn.textContent = num;
    btn.className = "btn " + (num === paginaActual ? "btn-primary" : "btn-light") + " mx-1";
    btn.onclick = () => {
        paginaActual = num;
        mostrarPagina(paginaActual, data);
    };
    contenedor.appendChild(btn);
}

function crearElipsis() {
    const span = document.createElement("span");
    span.textContent = "...";
    span.className = "mx-2";
    return span;
}


// ================= FILTROS =================
document.getElementById('filtrarBtn').addEventListener('click', () => {
    const desde = document.getElementById('fechaDesde').value;
    const hasta = document.getElementById('fechaHasta').value;

    const filtrado = datosOriginales.filter(item => {
        const fechaHora = parseFechaHora(item.fechaHora);
        const fechaDesde = desde ? new Date(desde + "T00:00:00") : null;
        const fechaHasta = hasta ? new Date(hasta + "T23:59:59") : null;

        return (!fechaDesde || fechaHora >= fechaDesde) &&
                (!fechaHasta || fechaHora <= fechaHasta);
    });

    paginaActual = 1;
    mostrarPagina(paginaActual, filtrado);
});

document.getElementById('limpiarBtn').addEventListener('click', () => {
    document.getElementById('fechaDesde').value = '';
    document.getElementById('fechaHasta').value = '';
    paginaActual = 1;
    mostrarPagina(paginaActual, datosOriginales);
});

// ================= CSV EXPORT =================
document.getElementById('csvBtn').addEventListener('click', () => {
    // 1. Agrupar igual que en mostrarPagina
    const grupos = {};
    datosOriginales.forEach(item => {
        const clave = `${item.producto}_${item.fechaHora}_${item.usuario}`;
        if (!grupos[clave]) {
            grupos[clave] = {
                producto: item.producto,
                fechaHora: item.fechaHora,
                usuario: item.usuario,
                lineas: {}
            };
        }
        grupos[clave].lineas[item.linea] = {peso: item.peso};
    });

    const listaGrupos = Object.values(grupos);

    // 2. Encabezados
    let csv = [];
    let encabezado = ["Producto", "Fecha", "Hora", "Usuario"];
    for (let i = 1; i <= NUM_LINEAS; i++) {
        CAMPOS.forEach(campo => {
            encabezado.push(`Línea ${i} ${campo}`);
        });
    }
    csv.push(encabezado.join(','));

    // 3. Filas
    listaGrupos.forEach(grupo => {
        const [fecha, hora] = grupo.fechaHora.split(/[\s,]+/);
        let fila = [
            grupo.producto,
            fecha,
            hora,
            grupo.usuario
        ];

        for (let i = 1; i <= NUM_LINEAS; i++) {
            CAMPOS.forEach(campo => {
                fila.push(grupo.lineas[i]?.[campo] ?? "");
            });
        }

        csv.push(fila.map(val => `"${val}"`).join(','));
    });

    // 4. Crear y descargar archivo
    const csvContent = csv.join('\n');
    const blob = new Blob([csvContent], {type: 'text/csv;charset=utf-8;'});

    const enlace = document.createElement('a');
    enlace.href = URL.createObjectURL(blob);
    enlace.download = 'datos_divisora.csv';
    enlace.style.display = 'none';
    document.body.appendChild(enlace);
    enlace.click();
    document.body.removeChild(enlace);
});

// ================= UTILIDAD FECHA =================
function parseFechaHora(fechaHoraStr) {
    // Ejemplo: "27/9/2025, 7:20:08 p.m."
    const [fecha, horaConMeridiano] = fechaHoraStr.split(', ');
    const [dia, mes, anio] = fecha.split('/').map(Number);

    const [horaMinSeg, meridiano] = horaConMeridiano.split(' ');
    let [hora, minutos, segundos] = horaMinSeg.split(':').map(Number);

    if (meridiano.toLowerCase() === 'p.m.' && hora < 12) {
        hora += 12;
    }
    if (meridiano.toLowerCase() === 'a.m.' && hora === 12) {
        hora = 0;
    }

    return new Date(anio, mes - 1, dia, hora, minutos, segundos);
}

// ================= AUTO FECHA HASTA =================
document.addEventListener('DOMContentLoaded', () => {
    const hoy = new Date();
    const yyyy = hoy.getFullYear();
    const mm = String(hoy.getMonth() + 1).padStart(2, '0');
    const dd = String(hoy.getDate()).padStart(2, '0');

    const fechaActual = `${yyyy}-${mm}-${dd}`;
    document.getElementById('fechaHasta').value = fechaActual;
});

