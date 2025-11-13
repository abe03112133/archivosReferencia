function filtrarPorFecha() {
    var fechaFiltro = document.getElementById('fechaFiltro').value;
    if (!fechaFiltro)
        return; // Si no se ha seleccionado una fecha, no hacer nada

    var filtroFecha = new Date(fechaFiltro);

    // Obtener todas las filas de la tabla
    var tabla = document.getElementById('dataTable');
    var filas = tabla.getElementsByTagName('tr');

    // Recorrer todas las filas (excluyendo la primera fila del encabezado)
    for (var i = 1; i < filas.length; i++) {
        var fila = filas[i];
        var celdaFecha = fila.getElementsByTagName('td')[0]; // Asumiendo que la fecha está en la segunda columna

        if (celdaFecha) {
            var fechaProduccion = new Date(celdaFecha.innerText);

            // Verificar si la fecha de producción es igual a la fecha seleccionada
            if (fechaProduccion.toDateString() !== filtroFecha.toDateString()) {
                fila.style.display = 'none'; // Ocultar la fila si no coincide
            } else {
                fila.style.display = ''; // Mostrar la fila si coincide
            }
        }
    }
}

function quitarFiltro() {
    // Limpiar el filtro y mostrar todas las filas
    document.getElementById('lineaFiltro').value = '';
    document.getElementById('fechaFiltro').value = '';
    var tabla = document.getElementById('dataTable');
    var filas = tabla.getElementsByTagName('tr');
    for (var i = 1; i < filas.length; i++) {
        filas[i].style.display = ''; // Mostrar todas las filas
    }
}

function exportarAExcel() {
    var tabla = document.getElementById('dataTable'); // Obtener la tabla
    var wb = XLSX.utils.table_to_book(tabla, {sheet: "Datos"}); // Convertir la tabla en libro de Excel
    var wbout = XLSX.write(wb, {bookType: 'xlsx', type: 'binary'}); // Convertir a formato binario

    // Función auxiliar para convertir a un ArrayBuffer
    function s2ab(s) {
        var buf = new ArrayBuffer(s.length);
        var view = new Uint8Array(buf);
        for (var i = 0; i < s.length; i++) {
            view[i] = s.charCodeAt(i) & 0xFF;
        }
        return buf;
    }

    // Crear un enlace para descargar el archivo
    var nombreArchivo = "Datos.xlsx"; // Nombre del archivo
    var blob = new Blob([s2ab(wbout)], {type: 'application/octet-stream'});
    var link = document.createElement("a");
    link.href = URL.createObjectURL(blob);
    link.download = nombreArchivo;
    link.click(); // Hacer clic en el enlace para descargar el archivo
}

function filtrarLinea() {
    var lineaFiltro = document.getElementById('lineaFiltro').value;
    if (!lineaFiltro || isNaN(lineaFiltro) || lineaFiltro < 1 || lineaFiltro > 8) {
        alert("Ingrese un número válido entre 1 y 8.");
        return;
    }

    var tabla = document.getElementById('dataTable');
    if (!tabla) {
        console.error("⚠️ Tabla no encontrada.");
        return;
    }

    var filas = tabla.getElementsByTagName('tbody')[0].getElementsByTagName('tr');

    for (var i = 0; i < filas.length; i++) {
        var celdas = filas[i].getElementsByTagName('td');

        if (celdas.length < 9) { // Asegurar que la columna "Línea" existe
            console.warn("⚠️ Fila " + i + " no tiene suficientes columnas.");
            continue;
        }

        var celdaLinea = celdas[8]; // Asegurar que esta es la columna correcta
        var lineaTexto = celdaLinea.textContent.trim(); // Limpiar espacios
        var linea = parseInt(lineaTexto, 10);

        console.log(`Fila ${i}: Línea en tabla = ${linea}, Línea filtro = ${parseInt(lineaFiltro, 10)}`);

        if (linea === parseInt(lineaFiltro, 10)) {
            filas[i].style.display = ''; // Mostrar si coincide
        } else {
            filas[i].style.display = 'none'; // Ocultar si no coincide
        }
    }
}


function mostrarObservacion(observacion) {
    // Asignar el texto de la observación al modal
    document.getElementById('observacionText').innerText = observacion;
    // Mostrar el modal
    $('#observacionModal').modal('show');
}