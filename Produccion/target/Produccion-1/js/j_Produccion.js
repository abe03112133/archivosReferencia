document.getElementById("continuarBtn1").addEventListener("click", function() {
    
		// Obtener valores de los inputs
		const batchId = document.getElementById("batchId").value;
		const fecha = document.getElementById("fecha").value;
		const hora = document.getElementById("hora").value;
		const silo = document.getElementById("silo").value;
		const harina = document.getElementById("harina").value;
		const azucar = document.getElementById("azucar").value;
		
		
		if (silo === "0") {
			alert("Por favor seleccione un silo de descarga.");
			return;
		}
		// Validar que los campos no estén vacíos
		if (!batchId || !fecha || !hora || !silo || !harina || !azucar) {
			alert("Por favor, complete todos los campos antes de continuar.");
			return;
		}
		if (document.getElementById("batchId2").textContent) {
			alert("Hay un batch pendiente en la seleccion de amasadoras.");
			return;
		}

		// Crear objeto con los datos
		const nuevoRegistro = {
			batchId,
			fecha,
			hora,
			silo,
			harina,
			azucar
		};

		// Obtener los registros almacenados en localStorage
		let registros = JSON.parse(localStorage.getItem("registrosProduccion")) || [];

		// Agregar el nuevo registro
		registros.push(nuevoRegistro);

		// Guardar nuevamente en localStorage
		localStorage.setItem("registrosProduccion", JSON.stringify(registros));

		alert("Datos guardados correctamente.");
		
		document.getElementById("batchId").value = "";
		document.getElementById("harina").value = "";
		document.getElementById("azucar").value = "";
		document.getElementById("batchId2").textContent = batchId;
});


// Función para agregar la amasadora al registro correspondiente
document.getElementById("continuarBtn2").addEventListener("click", function() {
    const batchId2 = document.getElementById("batchId2").textContent.trim();
    const amasadoraSeleccionada = document.querySelector('input[name="amasadora"]:checked');

    if (!batchId2 || !amasadoraSeleccionada) {
        alert("Por favor, seleccione una amasadora antes de continuar.");
        return;
    }

    let registros = JSON.parse(localStorage.getItem("registrosProduccion")) || [];

    // Buscar el registro correspondiente por batchId
    let registro = registros.find(r => r.batchId === batchId2);
    if (registro) {
        registro.amasadora = amasadoraSeleccionada.value;
        localStorage.setItem("registrosProduccion", JSON.stringify(registros));
        alert("Amasadora asignada correctamente.");
		
		
			// Determinar a qué amasadora se debe asignar el BatchId
			const amasadoraId = amasadoraSeleccionada.value === "amasadora1" ? "1" : "2";
			const targetSpanId = amasadoraId === "1" ? "batchIdBat1" : "batchIdBat2";
			document.getElementById(targetSpanId).textContent = batchId2;
			document.getElementById("batchId2").textContent = "";
			// Desmarcar la selección de amasadora
			amasadoraSeleccionada.checked = false;
			actualizarBotonesAmasadora();
		
		
    } else {
        alert("No se encontró un registro con ese Batch ID.");
    }
});
/**
 * Actualizar el estado de los botones de las amasadoras.
 * Se ocultan las opciones de una amasadora si ya tiene un BatchId asignado.
 */
function actualizarBotonesAmasadora() {
	// Consideramos que una amasadora está libre si su <span> correspondiente está vacío
	const amasadora1Libre = document.getElementById("batchIdBat1").textContent.trim() === "";
	const amasadora2Libre = document.getElementById("batchIdBat2").textContent.trim() === "";

	document.getElementById("amasadora1").parentElement.style.display = amasadora1Libre ? "inline-block" : "none";
	document.getElementById("amasadora2").parentElement.style.display = amasadora2Libre ? "inline-block" : "none";
}

