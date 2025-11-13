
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

/** Evento para abrir los datos en otra pestaña
*
*
*/
document.getElementById("verDatosBtn").addEventListener("click", function() {
    const url = 'tabla.html';  // URL de la página donde se mostrarán los datos guardados
    window.open(url, '_blank');  // Abre la página en una nueva pestaña
});


/**
 * Variables temporales.
 */
let fechaTemp, horaTemp, batchIdTemp, harinaTemp, azucarTemp, numeroTemp, horaInicioTemp, tempHarinaTemp, cantAguaTemp, tempMasaTemp;

/**
 * Eventos asociados a botones y campos de entrada.
 */
document.getElementById("siguienteBtn").addEventListener("click", guardarDatosTemporales);
document.getElementById("continuarBtn").addEventListener("click", asignarBatchAmasadora);
document.getElementById('silo').addEventListener('change', cambioSilo);

/**
 * Actualizar el estado de los botones de las amasadoras.
 */
function actualizarBotonesAmasadora() {
    const amasadora1Libre = !document.getElementById("idAmasadora1").value;
    const amasadora2Libre = !document.getElementById("idAmasadora2").value;

    document.getElementById("amasadora1").parentElement.style.display = amasadora1Libre ? "inline-block" : "none";
    document.getElementById("amasadora2").parentElement.style.display = amasadora2Libre ? "inline-block" : "none";
}

/**
 * Guardar datos en localStorage.
 * @param {number} amasadoraId - Identificador de la amasadora.
 */
function guardarDatos(amasadoraId) {
    const amasadoraInput = amasadoraId === 1 ? "idAmasadora1" : "idAmasadora2";
    const batchId = document.getElementById(amasadoraInput).value;

    if (!batchId) {
        alert("Debe ingresar un BatchId.");
        return;
    }

    const tempHarina = document.getElementById(`tempHarina${amasadoraId}`).value;
    const tempAgua = document.getElementById(`tempAgua${amasadoraId}`).value;
    const cantidadAgua = document.getElementById(`cantidadAgua${amasadoraId}`).value;
    const horaInicio = document.getElementById(`horaInicio${amasadoraId}`).value;
    const horaFinal = document.getElementById(`horaFinal${amasadoraId}`).value;
    const tempMasa = document.getElementById(`tempMasa${amasadoraId}`).value;

    const datosBatch = {
        fecha: fechaTemp,
        hora: horaTemp,
        silo: siloTemp,
        batchId: batchId,
        harina: harinaTemp,
        azucar: azucarTemp,
        tempHarina: tempHarina,
        tempAgua: tempAgua,
        cantidadAgua: cantidadAgua,
        amasadora: amasadoraId.toString(),
        horaInicio: horaInicio,
        horaFinal: horaFinal,
        tempMasa: tempMasa,
    };

    const batchData = JSON.parse(localStorage.getItem("batchData")) || [];
    batchData.push(datosBatch);
    localStorage.setItem("batchData", JSON.stringify(batchData));

    alert("Datos guardados exitosamente.");

    limpiarCamposAmasadora(amasadoraId);
    actualizarBotonesAmasadora();
	
	// Regresar al paso 1
	document.getElementById(`guardarBtn${amasadoraId}`).style.display = 'none';
    currentStep = 1; // Resetear el paso a 1
    const currentElement = document.getElementById(`step${amasadoraId}_${currentStep}`);
    if (currentElement) {
        currentElement.hidden = false;
    }

    // Deshabilitar el botón "Regresar" porque estamos en el primer paso
    const regresarButton = document.getElementById(`prev {amasadoraId}`);
    regresarButton.disabled = true;

    // Activar el botón "Continuar" ya que el paso 1 está visible
    const continuarButton = document.getElementById(`cnt${amasadoraId}`);
    continuarButton.disabled = false;
	
	
}

/**
 * Guardar datos temporales y validar campos.
 */
function guardarDatosTemporales() {
    if (document.getElementById("batchId2").value) {
        alert("Hay un batch pendiente en la seleccion de amasadoras.");
        return;
    }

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

    if (!fechaTemp || !horaTemp || !batchIdTemp || !harinaTemp || !azucarTemp) {
        alert("Por favor, complete todos los campos antes de continuar.");
        return;
    }

    document.getElementById("batchId").value = "";
    document.getElementById("harina").value = "";
    document.getElementById("azucar").value = "";
    document.getElementById("batchId2").value = batchIdTemp;
}

/**
 * Asignar BatchId a una amasadora seleccionada.
 */
function asignarBatchAmasadora() {
    const selectedAmasadora = document.querySelector('input[name="amasadora"]:checked');

    if (document.getElementById("batchId2").value === "") {
        alert("No hay batch para continuar.");
        return;
    }

    if (!selectedAmasadora) {
        alert("Por favor selecciona una amasadora.");
        return;
    }

    const amasadoraId = selectedAmasadora.value === "amasadora1" ? "1" : "2";
    const amasadoraInput = amasadoraId === "1" ? "idAmasadora1" : "idAmasadora2";

    document.getElementById(amasadoraInput).value = batchIdTemp;
    document.getElementById("batchId2").value = "";
    selectedAmasadora.checked = false;
    actualizarBotonesAmasadora();
}

/**
 * Cambiar el valor del silo.
 */
function cambioSilo() {
    const siloInput = document.getElementById('silo');
    siloInput.disabled = false;
    siloInput.value = siloInput.value != 1 ? 1 : 2;
    siloInput.disabled = true;
}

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
 * Validar rango de valores permitidos en campos de entrada.
 * @param {string} fieldId - ID del campo.
 * @param {number} min - Valor mínimo permitido.
 * @param {number} max - Valor máximo permitido.
 */
function validateRange(fieldId, min, max) {
    const field = document.getElementById(fieldId);
    const value = parseFloat(field.value);

    if (!isNaN(value) && (value < min || value > max)) {
        field.classList.add('input-error');
    } else {
        field.classList.remove('input-error');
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
    document.getElementById(amasadoraId === 1 ? "idAmasadora1" : "idAmasadora2").value = "";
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
    const amasadoraKey = `amasadora${amasadoraId}`;
    const currentStep = currentSteps[amasadoraKey];

    // Ocultar el paso actual
    const currentElement = document.getElementById(`step${amasadoraId}_${currentStep}`);
    if (currentElement) {
        currentElement.hidden = true;
    }

    // Incrementar el paso actual
    currentSteps[amasadoraKey]++;

    // Mostrar el siguiente paso
    const nextStep = currentSteps[amasadoraKey];
    const nextElement = document.getElementById(`step${amasadoraId}_${nextStep}`);
    if (nextElement) {
        nextElement.hidden = false;
    }

    // Activar el botón "Regresar" si no estamos en el primer paso
    const regresarButton = document.getElementById(`prev${amasadoraId}`);
    if (nextStep > 1) {
        regresarButton.disabled = false;
    }

    // Si no hay más pasos, deshabilitar el botón "Continuar"
    const continuarButton = document.getElementById(`cnt${amasadoraId}`);
    if (!nextElement) {
        continuarButton.disabled = true;
    }
}

/**
 * Navegar al paso anterior de una amasadora específica.
 * @param {number} amasadoraId - Identificador de la amasadora (1 o 2).
 */
function pasoAnterior(amasadoraId) {
    const amasadoraKey = `amasadora${amasadoraId}`;
    const currentStep = currentSteps[amasadoraKey];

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
    const continuarButton = document.getElementById(`cnt${amasadoraId}`);
    continuarButton.disabled = false;
}

function inicio(amasadoraId) {
	
    const horaActual = new Date().toLocaleTimeString();
	if(document.getElementById(`idAmasadora${amasadoraId}`).value){ 
    document.getElementById(`horaInicio${amasadoraId}`).value = horaActual;
	}
	else{
    alert("No hay batch selecionado.");}
}

function final(amasadoraId) {
    const horaActual = new Date().toLocaleTimeString();
    document.getElementById(`horaFinal${amasadoraId}`).value = horaActual;
}


/////////////////////////////////////////////////////////////////////////////////

/**

Otras funciones de relleno

**/

const selectElement = document.getElementById("empleadosSelect");

    // Iterar sobre la lista de empleados y agregar los números al select
    empleados.forEach(empleado => {
      const option = document.createElement("option");
      option.value = empleado.numeroEmpleado;
      option.textContent = empleado.numeroEmpleado;
      selectElement.appendChild(option);
    });




