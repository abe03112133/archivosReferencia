// Lógica de navegación para Batidora 1
 function siguiente1() {
    const batchIdB = document.getElementById("batchB1").textContent.trim();
    if (!batchIdB) {
        showModal("No hay un Batch descargado...", true);
        return;
    }
    navigateSteps("1", "next");
}

function regresar1() {
    const batchIdB = document.getElementById("batchB1").textContent.trim();
    if (!batchIdB) {
        showModal("No hay un Batch descargado...", true);
        return;
    }
    navigateSteps("1", "prev");
}

// Lógica de navegación para Batidora 2
function siguiente2() {
    const batchIdB = document.getElementById("batchB2").textContent.trim();
    if (!batchIdB) {
        showModal("No hay un Batch descargado...", true);
        return;
    }
    navigateSteps("2", "next");
}

function regresar2() {
    const batchIdB = document.getElementById("batchB2").textContent.trim();
    if (!batchIdB) {
        showModal("No hay un Batch descargado...", true);
        return;
    }
    navigateSteps("2", "prev");
}

function navigateSteps(batidoraNumber, direction) {
    const prefix = "step" + batidoraNumber + "_";
    const steps = document.querySelectorAll('[id^="' + prefix + '"]');
    const totalSteps = steps.length; // Número total de pasos
    const currentStep = getCurrentStep(batidoraNumber);

    if (!currentStep)
        return;

    let currentStepNumber = parseInt(currentStep.dataset.stepnumber); // Obtener el número del paso actual
    let nextStepIndex = direction === "next" ? currentStepNumber + 1 : currentStepNumber - 1;

    // Evitar que se salga del rango
    if (nextStepIndex < 1 || nextStepIndex > totalSteps)
        return;

    currentStep.hidden = true; // Ocultar paso actual
    let nextStep = document.getElementById(prefix + nextStepIndex);

    if (nextStep) {
        nextStep.hidden = false; // Mostrar siguiente paso
    }
}

function getCurrentStep(batidoraNumber) {
    const prefix = "step" + batidoraNumber + "_";
    let steps = document.querySelectorAll('[id^="' + prefix + '"]');
    // Busca el paso visible actualmente
    for (let i = 0; i < steps.length; i++) {
        if (!steps[i].hidden) {
            return steps[i];
        }
    }
    return null; // Si no hay paso visible, retorna null
}
// Esta función asegura que el primer paso sea visible al inicio
function setInitialStep(batidoraNumber) {
    const firstStep = document.getElementById("step" + batidoraNumber + "_1");
    if (firstStep) {
        firstStep.hidden = false;
    }
}
// Función para guardar los valores en localStorage
function guardarValores() {
    // Guardar valores de los inputs
    const inputs = document.querySelectorAll("#formBatidora1 input, #formBatidora2 input");
    inputs.forEach(input => {
        localStorage.setItem(input.id, input.value);
    });

    // Guardar valores de los span
    localStorage.setItem("batchB1", document.getElementById("batchB1").innerText);
    localStorage.setItem("batchB2", document.getElementById("batchB2").innerText);
    localStorage.setItem("batchIdS", document.getElementById("batchIdS").innerText);
    localStorage.setItem("azucar", document.getElementById("azucarT").value);
    localStorage.setItem("harina", document.getElementById("harinaT").value);

    // Guardar selección de batidora
    const batidoraSeleccionada = document.querySelector('input[name="batidora"]:checked');
    if (batidoraSeleccionada) {
        localStorage.setItem("batidoraSeleccionada", batidoraSeleccionada.value);
    }
}
// Función para restaurar valores sin borrar los datos del localStorage
function restaurarValores() {
    // Restaurar valores de los inputs
    const inputs = document.querySelectorAll("#formBatidora1 input, #formBatidora2 input");
    inputs.forEach(input => {
        const valorGuardado = localStorage.getItem(input.id);
        if (valorGuardado !== null) {
            input.value = valorGuardado;
        }
    });

    // Restaurar valores de los span
    if (localStorage.getItem("batchB1")) {
        document.getElementById("batchB1").innerText = localStorage.getItem("batchB1");
    }
    if (localStorage.getItem("batchB2")) {
        document.getElementById("batchB2").innerText = localStorage.getItem("batchB2");
    }
    if (localStorage.getItem("batchIdS")) {
        document.getElementById("batchIdS").innerText = localStorage.getItem("batchIdS");
    }
    if (localStorage.getItem("azucar")) {
        document.getElementById("azucarT").value = localStorage.getItem("azucar");
    }
    if (localStorage.getItem("harina")) {
        document.getElementById("harinaT").value = localStorage.getItem("harina");
    }

    // Restaurar selección de batidora si existe
    const batidoraSeleccionada = localStorage.getItem("batidoraSeleccionada");
    if (batidoraSeleccionada) {
        document.getElementById(`batidora${batidoraSeleccionada}`).checked = true;
    }
    
    // Guardar temporalmente el valor de 'registrosSeleccion'
    const registrosSeleccion = localStorage.getItem("registrosSeleccion");

    // Limpiar todo el localStorage
    localStorage.clear();

    // Restaurar el valor de 'registrosSeleccion'
    if (registrosSeleccion !== null) {
        localStorage.setItem("registrosSeleccion", registrosSeleccion);
    }
}

