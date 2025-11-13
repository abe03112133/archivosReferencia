
document.addEventListener('DOMContentLoaded', iniciar);

/**
 * Inicialización de valores en la interfaz.
 */
 // Código JavaScript para inicializar fecha y hora
function iniciar() {
    const fechaInput = document.getElementById('fecha');
    const horaInput = document.getElementById('hora');
    const siloInput = document.getElementById('silo');

    const fecha = new Date();
    const year = fecha.getFullYear();
    const month = (fecha.getMonth() + 1).toString().padStart(2, '0');
    const day = fecha.getDate().toString().padStart(2, '0');
    const horas = fecha.getHours().toString().padStart(2, '0');
    const minutos = fecha.getMinutes().toString().padStart(2, '0');
    const segundos = fecha.getSeconds().toString().padStart(2, '0');

    fechaInput.value = `${year}-${month}-${day}`;
    horaInput.value = `${horas}:${minutos}:${segundos}`;
    siloInput.value = 0;

    actualizarBotonesAmasadora();
}

/**
 * Variables temporales.
 */
let fechaTemp, horaTemp, siloTemp, batchIdTemp, harinaTemp, azucarTemp;

/**
 * Eventos asociados a botones y campos de entrada.
 */
document.getElementById("continuarBtn1").addEventListener("click", ContinuarASeleccion);
document.getElementById("continuarBtn2").addEventListener("click", asignarBatchAmasadora);


function ContinuarASeleccion() {

	fechaTemp = document.getElementById("fecha").value;
    horaTemp = document.getElementById("hora").value;
    batchIdTemp = document.getElementById("batchId").value;
    harinaTemp = document.getElementById("harina").value;
    azucarTemp = document.getElementById("azucar").value;
    siloTemp = document.getElementById("silo").value;
	
	
	if (siloTemp === "0") {
        alert("Por favor seleccione un silo de descarga.");
        return;
    }
	
    if (document.getElementById("batchId2").textContent) {
        alert("Hay un batch pendiente en la seleccion de amasadoras.");
        return;
    }
	
    if (!fechaTemp || !horaTemp || !batchIdTemp || !harinaTemp || !azucarTemp) {
        alert("Por favor, complete todos los campos antes de continuar.");
        return;
    }

	

    document.getElementById("batchId").value = "";
    document.getElementById("harina").value = "";
    document.getElementById("azucar").value = "";
    document.getElementById("batchId2").textContent = batchIdTemp;

}



function cambioSilo() {
    const siloInput = document.getElementById('silo');
    siloInput.disabled = false;
    siloInput.value = siloInput.value != 1 ? 1 : 2;
    siloInput.disabled = true;
}



/**
 * Validar rango de valores permitidos en campos de entrada.
 * @param {string} fieldId - ID del campo.
 * @param {number} min - Valor mínimo permitido.
 * @param {number} max - Valor máximo permitido.
 */
 
document.addEventListener('DOMContentLoaded', function () {
    const harinaInput = document.getElementById('harina');

    if (harinaInput) {
        harinaInput.addEventListener('input', function() {
			console.log('Evento input activado');
            validateRange('harina', 149.0, 151.0);
        });
    } else {
        console.log('El campo harina no se encontró');
    }
});



function validateRange(fieldId, min, max) {
    const field = document.getElementById(fieldId);
    const value = parseFloat(field.value);
    

    if (!field.value.trim() || isNaN(value)) {
        field.classList.remove('input-error');
        return;
    }

    if (value < min || value > max) {
       field.classList.add('input-error');
    } else {
       field.classList.remove('input-error');
    }
}



///////////////////////////////////////////////////////////

/**
 * Mostrar y ocultar el teclado numérico.
 */
let activeField = null;

document.addEventListener('click', (event) => {
    const numericKeypad = document.getElementById('numericKeypad');
});

function showKeypad(field) {
    activeField = field;
    const numericKeypad = document.getElementById('numericKeypad');
    const fieldRect = field.getBoundingClientRect();
}

function inputNumeric(value) {
    if (activeField) {
        if (value === 'C') {
            activeField.value = '';
        } else {
            if (value === '.' && activeField.value.includes('.')) return;
            activeField.value += value;
        }
    }

    if (activeField.id === 'harina') {
        validateRange('harina', 149.0, 151.0);
    } else if (activeField.id === 'azucar') {
        validateRange('azucar', 8.0, 9.0);
    }
}


/**
 * Limpiar los campos de entrada de una amasadora específica.
 * @param {number} amasadoraId - Identificador de la amasadora.
 */
function limpiarCamposAmasadora(amasadoraId) {
    document.getElementById(`tempHarina${amasadoraId}`).value = "";
    document.getElementById(`tempAgua${amasadoraId}`).value = "";
    document.getElementById(`cantidadAgua${amasadoraId}`).value = "";
    document.getElementById(`horaInicio${amasadoraId}`).value = "";
    document.getElementById(`horaFinal${amasadoraId}`).value = "";
    document.getElementById(`tempMasa${amasadoraId}`).value = "";
    document.getElementById(amasadoraId === 1 ? "batchIdBat1" : "batchIdBat2").value = "";
}


/**
 * 
 * Funciones para aplicacion de amasadoras.
 */
 let currentSteps = {
	amasadora1: 1,
	amasadora2: 1,
};

/**
 * Navegar al siguiente paso de una amasadora específica.
 * @param {number} amasadoraId - Identificador de la amasadora (1 o 2).
 */
function siguientePaso(amasadoraId) {
	if(document.getElementById(`batchIdBat${amasadoraId}`).textContent){ 
	
		const amasadoraKey = `amasadora${amasadoraId}`;
		const currentStep = currentSteps[amasadoraKey];
		const nextStep = currentStep + 1;

		// Comprobar si existe el siguiente paso
		const nextElement = document.getElementById(`step${amasadoraId}_${nextStep}`);
		if (!nextElement) {
			// Si no hay siguiente paso, deshabilitar el botón "Continuar" y salir de la función
			const continuarButton = document.getElementById(`sig${amasadoraId}`);
			continuarButton.disabled = true;
			return;
		}

		// Ocultar el paso actual
		const currentElement = document.getElementById(`step${amasadoraId}_${currentStep}`);
		if (currentElement) {
			currentElement.hidden = true;
		}

		// Mostrar el siguiente paso y actualizar el contador
		nextElement.hidden = false;
		currentSteps[amasadoraKey] = nextStep;

		// Activar el botón "Regresar" si no estamos en el primer paso
		const regresarButton = document.getElementById(`prev${amasadoraId}`);
		if (nextStep > 1) {
			regresarButton.disabled = false;
		}
	}
	else{
    alert("No hay batch en esta amasadora.");}
	
}

/**
 * Navegar al paso anterior de una amasadora específica.
 * @param {number} amasadoraId - Identificador de la amasadora (1 o 2).
 */
function pasoAnterior(amasadoraId) {
    const amasadoraKey = `amasadora${amasadoraId}`;
    const currentStep = currentSteps[amasadoraKey];
	if(document.getElementById(`batchIdBat${amasadoraId}`).textContent){ 
    
		// Ocultar el paso actual
		const currentElement = document.getElementById(`step${amasadoraId}_${currentStep}`);
		if (currentElement) {
			currentElement.hidden = true;
		}

		// Decrementar el paso actual
		currentSteps[amasadoraKey]--;

		// Mostrar el paso anterior
		const prevStep = currentSteps[amasadoraKey];
		const prevElement = document.getElementById(`step${amasadoraId}_${prevStep}`);
		if (prevElement) {
			prevElement.hidden = false;
		}

		// Deshabilitar el botón "Regresar" si estamos en el primer paso
		const regresarButton = document.getElementById(`prev${amasadoraId}`);
		if (prevStep === 1) {
			regresarButton.disabled = true;
		}

		// Activar el botón "Continuar"
		const continuarButton = document.getElementById(`sig${amasadoraId}`);
		continuarButton.disabled = false;
	}
	else{
    alert("No hay batch en esta amasadora.");}
	
}


function inicio(amasadoraId) {
	const horaActual = new Date().toLocaleTimeString();
	if(document.getElementById(`batchIdBat${amasadoraId}`).textContent){ 
    document.getElementById(`horaInicio${amasadoraId}`).value = horaActual;
	}
	else{
    alert("No hay batch en esta amasadora.");}
}

function final(amasadoraId) {
    const horaActual = new Date().toLocaleTimeString();
    document.getElementById(`horaFinal${amasadoraId}`).value = horaActual;
}








/**
 * Asignar BatchId a una amasadora seleccionada.
 */
function asignarBatchAmasadora() {
	// Obtener el elemento que muestra el BatchId en el formulario de selección
	const batchSelectionSpan = document.getElementById("batchId2");
	const batchId = batchSelectionSpan.textContent.trim();

	// Verificar si hay un BatchId para asignar
	if (batchId === "") {
		alert("No hay batch para continuar.");
		return;
	}

	// Obtener la amasadora seleccionada (radio button)
	const selectedAmasadora = document.querySelector('input[name="amasadora"]:checked');
	if (!selectedAmasadora) {
		alert("Por favor selecciona una amasadora.");
		return;
	}

	// Determinar a qué amasadora se debe asignar el BatchId
	const amasadoraId = selectedAmasadora.value === "amasadora1" ? "1" : "2";

	// Según la selección, asignar el BatchId al <span> correspondiente
	const targetSpanId = amasadoraId === "1" ? "batchIdBat1" : "batchIdBat2";
	document.getElementById(targetSpanId).textContent = batchId;

	// Borrar el BatchId del formulario de selección
	batchSelectionSpan.textContent = "";

	// Desmarcar el radio button seleccionado
	selectedAmasadora.checked = false;

	// Actualizar la visualización de los botones de selección
	actualizarBotonesAmasadora();
}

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
