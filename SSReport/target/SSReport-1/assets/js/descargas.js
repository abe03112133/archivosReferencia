
function showModal(message, isError = false) {
    // Cambiar el mensaje del modal
    document.getElementById('modalMessageBody').textContent = message;

    // Si es un error, puedes cambiar el color o el estilo del modal
    const modalTitle = document.getElementById('messageModalLabel');
    if (isError) {
        modalTitle.style.color = 'red';  // Cambiar el color del título a rojo si es un error
    } else {
        modalTitle.style.color = 'green';  // Verde si es éxito
    }

    // Mostrar el modal
    $('#messageModal').modal('show');
    // Cierra el modal automáticamente después de 3 segundos
    setTimeout(() => {
        $('#messageModal').modal('hide');
    }, 1500);
}

function setHoraInicio(id, bat) {
    const batchIdB = document.getElementById(bat).textContent.trim();
    if (!batchIdB) {
        showModal("No hay un Batch descargado...", true);
        return;
    }
    const time = getCurrentTime();
    document.getElementById(id).value = time;
}

function setHoraFinal(id) {
    const time = getCurrentTime();
    document.getElementById(id).value = time;
}

function validarRango(fieldId, min, max) {
    const field = document.getElementById(fieldId);
    const value = parseFloat(field.value);
    // Validar si el valor es vacío o no es un número
    if (!field.value.trim() || isNaN(value)) {
        showModal("Datos incorrectos.", true);
        return false;
    }
    // Validación de rango
    if (value < min || value > max) {
        // Mostrar mensaje de error
        showModal("Fuera del rango.", true);
        return false;
    } else {
        return true;
    }
}

function cambioSilo() {
    const siloInput = document.getElementById('siloT');
    siloInput.disabled = false;
    if (siloInput.value === "1") {
        siloInput.value = "2";
    } else {
        siloInput.value = "1";
    }
    siloInput.disabled = true;
}

function asignarSilo(){
    const siloInput = document.getElementById('siloT');
    
    console.log("Valor actual de siloT:", siloInput.value);
    document.getElementById('cam').value = siloInput.value;
}

function actualizarBotonesB() {
    // Consideramos que una amasadora está libre si su <span> correspondiente está vacío
    const amasadora1Libre = document.getElementById("batchB1").textContent.trim() === "";
    const amasadora2Libre = document.getElementById("batchB2").textContent.trim() === "";

    document.getElementById("batidora1").parentElement.style.display = amasadora1Libre ? "inline-block" : "none";
    document.getElementById("batidora2").parentElement.style.display = amasadora2Libre ? "inline-block" : "none";
}

function isMobilePhone() {
    return /Android|iPhone|iPod/i.test(navigator.userAgent) && !window.matchMedia("(min-width: 768px)").matches;
}

function seleccionarProduccion(elemento, idProd) {
    document.getElementById("prodActiva").textContent = elemento.textContent;
    document.getElementById("prodActual").value = idProd;
    cerrarModal();
}

function abrirModal() {
    let modal = document.getElementById("modalProduccion");
    // Mostrar el modal con la animación de fade y evitar que se cierre al hacer clic fuera de él
    $(modal).modal('show');
}

function cerrarModal() {
    let modal = document.getElementById("modalProduccion");
    // Cerrar el modal con la animación de fade
    $(modal).modal('hide');
}

window.onload = function () {
    document.getElementById('siloT').value = "0"; // Inicializar como 0
    document.getElementById('cam').value = "0"; // Inicializar como 0
    setInitialStep(1); // Mostrar el primer paso para Batidora 1
    setInitialStep(2); // Mostrar el primer paso para Batidora 2
    restaurarValores();
    actualizarBotonesB();
    document.getElementById("step1_1").dataset.sN;

};

window.addEventListener('beforeunload', function (event) {
    // Puedes mostrar un mensaje personalizado de advertencia
    event.returnValue = "¿Estás seguro de que quieres salir?"; // Algunos navegadores mostrarán este mensaje
});

document.addEventListener("DOMContentLoaded", function () {
    let prodActiva = document.getElementById("prodActiva").textContent.trim();
    if (!prodActiva) {
        abrirModal();
    }

    if (isMobilePhone()) {
        document.querySelector(".numeric-keypad").style.display = "none";
    }

});


