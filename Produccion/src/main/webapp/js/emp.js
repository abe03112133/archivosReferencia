const usuarios = [
    {usuario: "Omar Sotelo", numero: "105"},
    {usuario: "Horacio Rubio", numero: "114"},
    {usuario: "Ulises Pichardo", numero: "83"},
    {usuario: "Felipe Alvarez", numero: "102"},
    {usuario: "Antonio Lopez", numero: "69"},
    {usuario: "Antonio Alcala", numero: "74"},
    {usuario: "Luis Garcia", numero: "59"},
    {usuario: "Sarahi Hurtado", numero: "62"},
    {usuario: "Fernando Ponce", numero: "134"},
    {usuario: "Karolina Lopez", numero: "72"},
    {usuario: "Brigido Arteaga", numero: "129"},
    {usuario: "Fabian Cortez", numero: "101"}, 
    {usuario: "Nancy Mercado", numero: "115"},
    {usuario: "Carlos Lopez", numero: "171"},
    {usuario: "JuanManuel Lopez", numero: "66"},
    {usuario: "Abel Mendez", numero: "73"}
];


function mostrarModal() {
    document.getElementById("loginModal").style.display = "flex";
}

function cerrarModal() {
    document.getElementById("loginModal").style.display = "none";
    document.getElementById("numeroEmpleado").value = "";
}

function actualizarUsuarioUI() {
    const userInfo = JSON.parse(localStorage.getItem("usuario"));
    const loginLink = document.querySelector(".login a");
    const usuarioSpan = document.querySelector(".login span");

    if (userInfo && userInfo.usuario) {
        usuarioSpan.textContent = userInfo.usuario;
        loginLink.textContent = "Cerrar Sesión";
        loginLink.onclick = cerrarSesion;
    } else {
        usuarioSpan.textContent = "Usuario";
        loginLink.textContent = "Iniciar Sesión";
        loginLink.onclick = mostrarModal;
    }
}

function cerrarSesion() {
    localStorage.removeItem("usuario");
    actualizarUsuarioUI();
}

document.addEventListener("DOMContentLoaded", () => {
    // Solo llamar si la función existe
    if (typeof inicializarFormulario === "function") {
        inicializarFormulario();
    }
    actualizarUsuarioUI();

    document.getElementById("btnLogin").addEventListener("click", function () {
        const numeroIngresado = document.getElementById("numeroEmpleado").value.trim();
        const usuarioEncontrado = usuarios.find(u => u.numero === numeroIngresado);

        if (usuarioEncontrado && usuarioEncontrado.usuario) {
            localStorage.setItem("usuario", JSON.stringify(usuarioEncontrado));
            cerrarModal();
            actualizarUsuarioUI();
        } else {
            alert("Número de empleado no válido.");
        }
    });
});
