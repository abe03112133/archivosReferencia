function inicializarFormulario() {
    return;
}
document.getElementById("submitHorno").addEventListener("click", function () {
    const usuario = JSON.parse(localStorage.getItem("usuario"));

    if (!usuario || !usuario.usuario) {
        alert("Debe iniciar sesión para guardar los datos.");
        return;
    }

    const campos = [
        "tempProofer", "humedadProofer", "tiempoMinProofer", "tiempoSegProofer", "cortadora",
        "tempHorno1", "tempHorno2", "tempHorno3", "tempHorno4",
        "salidaHorno1", "salidaHorno2", "salidaHorno3", "salidaHorno4",
        "valvula1", "valvula2", "valvula3", "valvula4", "valvula5",
        "tiempoMinHorno", "tiempoSegHorno", "tiempoMinEnfriador", "tiempoSegEnfriador",
        "tempCongelador", "tiempoMinCongelador", "tiempoSegCongelador"
    ];

    let datosFormulario = {};
    let camposVacios = [];

    datosFormulario["usuario"] = usuario.usuario;
    datosFormulario["fechaHora"] = new Date().toISOString();

    campos.forEach(campo => {
        let valor = document.getElementById(campo).value.trim();
        if (valor === "")
            camposVacios.push(campo);
        datosFormulario[campo] = valor;
    });

    if (camposVacios.length > 0) {
        alert("Por favor, complete todos los campos antes de guardar.");
        return;
    }

    // Enviar datos al servlet

    const protocol = window.location.protocol === 'https:' ? 'https:' : 'http:';
    const host = window.location.hostname;
    const port = window.location.protocol === 'https:' ? '' : ':8080';

    fetch(`${protocol}//${host}${port}/Produccion/SVequipos`, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(datosFormulario)
    })
            .then(response => response.text())
            .then(data => {
                alert(data);
                campos.forEach(campo => document.getElementById(campo).value = "");
            })
            .catch(error => {
                console.error("Error al enviar los datos:", error);
                alert("Ocurrió un error al guardar los datos.");
            });
});