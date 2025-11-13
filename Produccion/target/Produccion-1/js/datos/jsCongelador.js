
let datosOriginales = [];
let paginaActual = 1;
const filasPorPagina = 20; // Número de filas por página
const NUM_LINEAS = 8;
const CAMPOS = ['Largo', 'Alto', 'Ancho', 'Peso', 'Temp_Salida'];

// Cargar datos al iniciar
const protocol = window.location.protocol === 'https:' ? 'https:' : 'http:';
const host = window.location.hostname;
const port = window.location.protocol === 'https:' ? '' : ':8080';

fetch(`${protocol}//${host}${port}/Produccion/SVcongelador`)
        .then(response => response.json())
        .then(data => {
            // Ordenar por fechaHora descendente
            data.sort((a, b) => new Date(b.fechaHora) - new Date(a.fechaHora));
            datosOriginales = data;
            crearEncabezado();
            mostrarPagina(1, datosOriginales);
        })
        .catch(error => {
            console.error('Error al obtener datos:', error);
        });

// ================= CREAR ENCABEZADO =================
function crearEncabezado() {
    const thead = document.getElementById('tablaDatos').querySelector('thead');
    thead.innerHTML = '';
    // Primera fila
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

    // Segunda fila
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
    const tabla = document.getElementById('tablaDatos').querySelector('tbody');
    tabla.innerHTML = "";
    // Agrupar por producto + fechaHora + usuario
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
        grupos[clave].lineas[item.linea] = {
            Largo: item.largo,
            Alto: item.alto,
            Ancho: item.ancho,
            Peso: item.peso,
            Temp_Salida: item.tempSalida
        };
    });
    const listaGrupos = Object.values(grupos);
    // Cortar en bloques según filasPorPagina
    const inicio = (pagina - 1) * filasPorPagina;
    const fin = inicio + filasPorPagina;
    const paginaGrupos = listaGrupos.slice(inicio, fin);
    // Crear filas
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
    // Construir botones de paginación
    construirPaginacion(listaGrupos.length, data);
}

function construirPaginacion(totalRegistros, data) {
    const contenedor = document.getElementById("paginacion");
    contenedor.innerHTML = "";
    const totalPaginas = Math.ceil(totalRegistros / filasPorPagina);
    if (totalPaginas <= 1)
        return;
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
    btnInfo.disabled = true;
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

// ================= FILTROS =================
document.getElementById('filtrarBtn').addEventListener('click', () => {
    const desde = document.getElementById('fechaDesde').value;
    const hasta = document.getElementById('fechaHasta').value;
    const filtrado = datosOriginales.filter(item => {
        const [fecha] = item.fechaHora.split(' ');
        return (!desde || fecha >= desde) && (!hasta || fecha <= hasta);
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

// ================= EXPORTAR CSV =================
document.getElementById('csvBtn').addEventListener('click', () => {
    const tabla = document.getElementById('tablaDatos');
    const filas = tabla.querySelectorAll('tr');
    let csv = [];
    filas.forEach(fila => {
        const columnas = fila.querySelectorAll('th, td');
        let filaCsv = [];
        columnas.forEach(col => {
            filaCsv.push('"' + col.innerText.replace(/"/g, '""') + '"');
        });
        csv.push(filaCsv.join(','));
    });
    const csvContent = csv.join('\n');
    const blob = new Blob([csvContent], {type: 'text/csv;charset=utf-8;'});
    const enlace = document.createElement('a');
    enlace.href = URL.createObjectURL(blob);
    enlace.download = 'datos_congelador.csv';
    enlace.style.display = 'none';
    document.body.appendChild(enlace);
    enlace.click();
    document.body.removeChild(enlace);
});

// ================= AUTO FECHA HASTA =================
document.addEventListener('DOMContentLoaded', () => {
    const hoy = new Date();
    const yyyy = hoy.getFullYear();
    const mm = String(hoy.getMonth() + 1).padStart(2, '0');
    const dd = String(hoy.getDate()).padStart(2, '0');
    const fechaActual = `${yyyy}-${mm}-${dd}`;
    document.getElementById('fechaHasta').value = fechaActual;
});