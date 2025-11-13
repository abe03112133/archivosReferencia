let campoActivo = null;

function mostrarTeclado(input) {
    campoActivo = input;  // Guardamos el campo de entrada que fue clickeado
    document.getElementById('teclado').style.display = 'block';
}

function ocultarTeclado() {
    document.getElementById('teclado').style.display = 'none';
}

function agregarNumero(numero) {
    if (campoActivo) {
        campoActivo.value += numero;
    }
}

function borrar() {
    if (campoActivo) {
        campoActivo.value = campoActivo.value.slice(0, -1);
    }
}

// Asegúrate de que este código solo se ejecute una vez que el DOM esté listo.
document.addEventListener('DOMContentLoaded', function () {
    // Generar el teclado y agregarlo al body
    const tecladoHTML = `
         <div class="teclado" id="teclado" style="display: none; position: fixed; bottom: 0; left: 0; right: 0; background-color: #fff; border-top: 2px solid #ccc; padding: 10px; box-shadow: 0 -2px 5px rgba(0,0,0,0.2); z-index: 9999;">
            <button onclick="agregarNumero('1')">1</button>
            <button onclick="agregarNumero('2')">2</button>
            <button onclick="agregarNumero('3')">3</button><br>
            <button onclick="agregarNumero('4')">4</button>
            <button onclick="agregarNumero('5')">5</button>
            <button onclick="agregarNumero('6')">6</button><br>
            <button onclick="agregarNumero('7')">7</button>
            <button onclick="agregarNumero('8')">8</button>
            <button onclick="agregarNumero('9')">9</button><br>
            <button onclick="borrar()">⌫</button>
            <button onclick="agregarNumero('0')">0</button>
            <button onclick="ocultarTeclado()">✔</button>
        </div>
    `;

    document.body.insertAdjacentHTML('beforeend', tecladoHTML);
console.log("Teclado insertado en el DOM");

    // Asignar la función de mostrar el teclado a los inputs con la clase 'input-num'
    const inputs = document.querySelectorAll('.teclado');
	console.log(inputs); // Verifica si selecciona los inputs correctamente
    inputs.forEach(input => {
        input.addEventListener('click', function() {
            mostrarTeclado(input);
        });
    });
});
