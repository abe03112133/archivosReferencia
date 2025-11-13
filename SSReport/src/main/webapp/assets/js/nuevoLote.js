function testDatosB1() {
    const tempHarina1 = document.getElementById("tempHarina1").value;
    const tempAgua1 = document.getElementById("tempAgua1").value;
    const cantidadAgua1 = document.getElementById("cantidadAgua1").value;
    const tempMasa1 = document.getElementById("tempMasa1").value;
    const horaInicio1 = document.getElementById("horaInicio1").value;
    const horaFinal1 = document.getElementById("horaFinal1").value;
    const batchIdB1 = document.getElementById("batchB1").textContent.trim();

    if (!tempHarina1 || !tempAgua1 || !cantidadAgua1 || !tempMasa1 || !horaInicio1 || !horaFinal1) {
        showModal("Por favor, complete todos los campos antes de continuar...", true);
        return false;
    }
    if (!batchIdB1) {
        showModal("No hay un Batch descargado...", true);
        return;
    }
    if (!validarRango('tempHarina1', 15, 30)) {
        return false;
    }
    if (!validarRango('tempAgua1', 0, 30)) {
        return false;
    }
    if (!validarRango('cantidadAgua1', 80, 99)) {
        return false;
    }
    if (!validarRango('tempMasa1', 20, 30)) {
        return false;
    }

    return true;
}

function testDatosB2() {

    const tempHarina2 = document.getElementById("tempHarina2").value;
    const tempAgua2 = document.getElementById("tempAgua2").value;
    const cantidadAgua2 = document.getElementById("cantidadAgua2").value;
    const tempMasa2 = document.getElementById("tempMasa2").value;
    const horaInicio2 = document.getElementById("horaInicio2").value;
    const horaFinal2 = document.getElementById("horaFinal2").value;
    const batchIdB = document.getElementById("batchB2").textContent.trim();

    if (!tempHarina2 || !tempAgua2 || !cantidadAgua2 || !tempMasa2 || !horaInicio2 || !horaFinal2) {
        showModal("Por favor, complete todos los campos antes de continuar...", true); // Mostrar modal de error

        return false;
    }
    if (!batchIdB) {
        showModal("No hay un Batch descargado...", true);
        return;
    }
    if (!validarRango('tempHarina2', 15, 30)) {
        // Si la validación falla, se detiene la ejecución
        return false;
    }
    if (!validarRango('tempAgua2', 0, 30)) {
        // Si la validación falla, se detiene la ejecución
        return false;
    }
    if (!validarRango('cantidadAgua2', 80, 99)) {
        // Si la validación falla, se detiene la ejecución
        return false;
    }
    if (!validarRango('tempMasa2', 20, 30)) {
        // Si la validación falla, se detiene la ejecución
        return false;
    }

    return true;
}

function guardarB2(button) {
    // Obtener el formulario padre
    const formBatidora2 = button.closest("form");
    const batchB2 = document.getElementById("batchB2").textContent.trim();
    event.preventDefault(); // Prevenir el comportamiento por defecto


    if (!testDatosB2()) {
        // Si la validación falla, se detiene la ejecución
        return;
    }

    // Obtener datos del localStorage
    let registrosS = JSON.parse(localStorage.getItem("registrosSeleccion")) || [];
    let registro = registrosS.find(r => r.batchIdS === batchB2);

    // Crear el objeto con los datos a enviar
    let datos = {
        tempHarina: document.getElementById("tempHarina2").value,
        tempAgua: document.getElementById("tempAgua2").value,
        cantidadAgua: document.getElementById("cantidadAgua2").value,
        tempMasa: document.getElementById("tempMasa2").value,
        horaInicio: document.getElementById("horaInicio2").value,
        horaFinal: document.getElementById("horaFinal2").value,
        usuario: document.getElementById("usuActual").value,
        produccion: document.getElementById("prodActual").value
    };
    // Si hay un registro en localStorage, agregar sus datos al objeto
    if (registro) {
        datos.silo = registro.siloS;
        datos.harina = registro.harinaS;
        datos.azucar = registro.azucarS;
        datos.batchId = registro.batchIdS;
        datos.hora = registro.horaS;
        datos.batidora = registro.batidora;
    }

    // Convertir datos a formato URL-encoded
    let bodyData = new URLSearchParams(datos).toString();

    // Enviar los datos con fetch
    fetch("nuevoLoteSV", {
        method: "POST",
        headers: {"Content-Type": "application/x-www-form-urlencoded"},
        body: bodyData
    })
            .then(response => response.text()) // Cambiar a .json() si el servidor devuelve JSON
            .then(data => {
                console.log("Respuesta del servidor:", data);

                // Si el servidor responde con éxito, eliminar el registro del localStorage
                let nuevosRegistros = registrosS.filter(r => r.batchIdS.trim() !== batchB2);
                console.log("Registros después de eliminar:", nuevosRegistros);

                if (nuevosRegistros.length > 0) {
                    localStorage.setItem("registrosSeleccion", JSON.stringify(nuevosRegistros));
                } else {
                    localStorage.removeItem("registrosSeleccion"); // Borra si ya no quedan registros
                }
                document.getElementById("batchB2").textContent = "";
                document.getElementById("step2_7").hidden = true;
                formBatidora2.reset();
                actualizarBotonesB();
                setInitialStep(2); // Mostrar el primer paso para Batidora

                alert("Datos guardados con éxito");
            })
            .catch(error => {
                console.error("Error en la solicitud:", error);
                alert("Hubo un error al guardar los datos");
            });
}

function guardarB1(button) {
    const formBatidora1 = button.closest("form");
    const batchB1 = document.getElementById("batchB1").textContent.trim();
    event.preventDefault(); // Prevenir el comportamiento por defecto

    if (!testDatosB1()) {
        return;
    }

    let registrosS = JSON.parse(localStorage.getItem("registrosSeleccion")) || [];

    let registro = registrosS.find(r => r.batchIdS === batchB1);

    let datos = {
        tempHarina: document.getElementById("tempHarina1").value,
        tempAgua: document.getElementById("tempAgua1").value,
        cantidadAgua: document.getElementById("cantidadAgua1").value,
        tempMasa: document.getElementById("tempMasa1").value,
        horaInicio: document.getElementById("horaInicio1").value,
        horaFinal: document.getElementById("horaFinal1").value,
        usuario: document.getElementById("usuActual").value,
        produccion: document.getElementById("prodActual").value
    };

    if (registro) {
        datos.silo = registro.siloS;
        datos.harina = registro.harinaS;
        datos.azucar = registro.azucarS;
        datos.batchId = registro.batchIdS;
        datos.hora = registro.horaS;
        datos.batidora = registro.batidora;
    }


    // Convertir datos a formato URL-encoded
    let bodyData = new URLSearchParams(datos).toString();

    // Enviar los datos con fetch
    fetch("nuevoLoteSV", {
        method: "POST",
        headers: {"Content-Type": "application/x-www-form-urlencoded"},
        body: bodyData
    })
            .then(response => response.text()) // Cambiar a .json() si el servidor devuelve JSON
            .then(data => {
                console.log("Respuesta del servidor:", data);

                // Si el servidor responde con éxito, eliminar el registro del localStorage
                let nuevosRegistros = registrosS.filter(r => r.batchIdS.trim() !== batchB1);

                if (nuevosRegistros.length > 0) {
                    localStorage.setItem("registrosSeleccion", JSON.stringify(nuevosRegistros));
                } else {
                    localStorage.removeItem("registrosSeleccion"); // Borra si ya no quedan registros
                }
                document.getElementById("batchB1").textContent = "";
                document.getElementById("step1_7").hidden = true;
                formBatidora1.reset();
                actualizarBotonesB();
                setInitialStep(1); // Mostrar el primer paso para Batidora
                alert("Datos guardados con éxito");
            })
            .catch(error => {
                console.error("Error en la solicitud:", error);
                alert("Hubo un error al guardar los datos");
            });
}

function guardarPolveo(button) {
    
    // Obtener el formulario padre  
    const formPolveo = button.closest("form");
    event.preventDefault(); // Prevenir el comportamiento por defecto

    
    if (!document.getElementById("prodActiva").textContent.trim()) {
        showModal("No hay Produccion cargada...", true);
        return;
    }
    if (!document.getElementById("polveo").value) {
        showModal("Por favor, ingrese una cantidad valida...", true);
        return;
    }
    if (!validarRango('polveo', 145, 155)) {
        // Si la validación falla, se detiene la ejecución
        return false;
    }
    // Crear el objeto con los datos a enviar
    let datos = {
        harina: document.getElementById("polveo").value,
        silo: siloInput.value,
        usuario: document.getElementById("usuActual").value,
        produccion: document.getElementById("prodActual").value
    };
    
    // Convertir datos a formato URL-encoded
    let bodyData = new URLSearchParams(datos).toString();

    // Enviar los datos con fetch
    fetch("nuevoPolveoSV", {
        method: "POST",
        headers: {"Content-Type": "application/x-www-form-urlencoded"},
        body: bodyData
    })
            .then(response => response.text()) // Cambiar a .json() si el servidor devuelve JSON
            .then(data => {
                console.log("Respuesta del servidor:", data);

                document.getElementById("polveo").value = "";

                alert("Datos guardados con éxito");
            })
            .catch(error => {
                console.error("Error en la solicitud:", error);
                alert("Hubo un error al guardar los datos");
            });
}

function testBatidoras() {
    const batchIdB2 = document.getElementById("batchB2").textContent.trim();
    const batchIdB1 = document.getElementById("batchB1").textContent.trim();

    if (batchIdB1 !== "" || batchIdB2 !== "") {
        showModal("Aun hay datos en las batidoras...", true);
        return false;
    }
    return true;
}

function continuarSeleccion() {
    // Obtener valores de los inputs
    
    if (!document.getElementById("prodActiva").textContent.trim()) {
        showModal("No hay Produccion cargada...", true);
        return;
    }
    const batchIdS = document.getElementById("batchIdT").value;
    const siloS = document.getElementById("siloT").value;
    const harinaS = document.getElementById("harinaT").value;
    const azucarS = document.getElementById("azucarT").value;
    const horaS = getCurrentTime();

    if (siloS === "0") {
        showModal("Por favor seleccione un silo de descarga.", true); // Mostrar modal de error
        return;
    }
    // Validar que los campos no estén vacíos
    if (!batchIdS || !siloS || !harinaS || !azucarS) {
        showModal("Por favor, complete todos los campos antes de continuar...", true); // Mostrar modal de error
        return;
    }
    // Validar el rango de la harina
    if (!validarRango('harinaT', 148.5, 151.5)) {
        // Si la validación falla, se detiene la ejecución
        return;
    }
    if (!validarRango('azucarT', 8.0, 9.0)) {
        // Si la validación falla, se detiene la ejecución
        return;
    }
    if (document.getElementById("batchIdS").textContent) {
        showModal("Hay un batch pendiente en la selección de amasadoras.", true); // Mostrar modal de error
        return;
    }
    // Crear objeto con los datos
    const RegistroS = {
        batchIdS,
        horaS,
        siloS,
        harinaS,
        azucarS
    };
    // Obtener los registros almacenados en localStorage
    let registrosS = JSON.parse(localStorage.getItem("registrosSeleccion")) || [];
    registrosS.push(RegistroS);
    try {
        localStorage.setItem("registrosSeleccion", JSON.stringify(registrosS));
    } catch (e) {
        showModal("Error al guardar los registros. Intenta de nuevo.", true);
    }

    document.getElementById("batchIdT").value = parseInt(batchIdS) + 1;
    document.getElementById("harinaT").value = "";
    document.getElementById("azucarT").value = "";
    document.getElementById("batchIdS").textContent = batchIdS;

}

function continuarBatidora() {
    const batchIdB = document.getElementById("batchIdS").textContent.trim();
    const batidoraSeleccionada = document.querySelector('input[name="batidora"]:checked');

    if (!batchIdB) {
        showModal("No hay un Batch descargado...", true);
        return;
    }
    if (!batidoraSeleccionada) {
        showModal("Seleccione una Batidora para continuar...", true);
        return;
    }

    let registros = JSON.parse(localStorage.getItem("registrosSeleccion")) || [];

    // Buscar el registro correspondiente por batchId
    let registro = registros.find(r => r.batchIdS === batchIdB);
    if (registro) {
        registro.batidora = batidoraSeleccionada.value;
        try {
            localStorage.setItem("registrosSeleccion", JSON.stringify(registros));
        } catch (e) {
            showModal("Error en la seleccion.", true);
        }
        // Determinar a qué amasadora se debe asignar el BatchId
        const Id = batidoraSeleccionada.value === "1" ? "1" : "2";
        const targetSpanId = Id === "1" ? "batchB1" : "batchB2";
        document.getElementById(targetSpanId).textContent = batchIdB;
        document.getElementById("batchIdS").textContent = "";
        // Desmarcar la selección de amasadora
        batidoraSeleccionada.checked = false;
        actualizarBotonesB();


    } else {
        showModal("No se puede cargar el Batch.", true);
    }
}

function nuevaProduccion() {

    if (!testBatidoras()) {
        return;
    }
    guardarValores();
    document.getElementById("formNuevaProd").submit();
}
