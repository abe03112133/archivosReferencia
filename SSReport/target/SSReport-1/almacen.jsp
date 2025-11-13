<%@page import="logica.Usuarios.Permiso"%>
<%@page import="logica.Usuarios.PuestoEmpleado"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/cabecera.jsp" %>
<style>
    .modal {
        display: none; /* Oculto por defecto */
        position: fixed;
        z-index: 1000;
        left: 0;
        top: 0;
        width: 100%;
        height: 100%;
        background-color: rgba(0, 0, 0, 0.5);
    }

    .modal-content {
        background-color: white;
        padding: 20px;
        border-radius: 10px;
        width: 300px;
        text-align: center;
        position: absolute;
        top: 50%;
        left: 50%;
        transform: translate(-50%, -50%);
    }

    .close {
        color: red;
        font-size: 20px;
        float: right;
        cursor: pointer;
    }
    .almacen {
        display: flex;
        flex-direction: column;
        gap: 10px;
        padding: 5px;
        width: 100%;
        overflow-x: auto; /* Permite desplazamiento horizontal si es necesario */
        box-sizing: border-box;
    }

    .fila {
        display: flex;
        flex-wrap: wrap; /* Permite que los slots se acomoden en varias líneas */
        gap: 3px;
        justify-content: flex-start;
        width: 100%;
    }

    .slot {
        border: 2px solid #333;
        padding: 5px;
        text-align: center;
        background-color: #f8f8f8;
        cursor: pointer;
        min-width: 50px; /* Tamaño mínimo */
        max-width: 240px; /* Tamaño máximo */
        position: relative;
        display: flex;
        flex-direction: column-reverse;
        align-items: center;
        flex-shrink: 0; /* Impide que los slots se encojan */
        transition: transform 0.3s ease; /* Suaviza la transición entre expandir y contraer */
    }

    .slot-fijo {
        background-color: #ccc;
        cursor: not-allowed;
    }

    .nivel {
        display: flex;
        justify-content: center;
        gap: 5px;
        cursor: pointer;
        border: 1px solid #ccc;
        padding: 2px;
        background-color: #f0f0f0;
        flex-direction: row;
    }

    .nivel .espacio {
        width: 16px;
        height: 16px;
        border: 1px solid #666;
        background-color: #ddd;
        display: none;
    }

    .expanded .nivel .espacio {
        display: block;
    }

    .ocupado {
        background-color: red !important;
    }

    /* Ajustes para pantallas pequeñas */
    @media (max-width: 768px) {
        .almacen {
            padding: 10px;
        }

        .fila {
            gap: 5px;
        }

        .slot {
            min-width: 50px; /* Ajusta el tamaño mínimo de los cuadros */
            max-width: 240px; /* Ajusta el tamaño máximo de los cuadros */
        }
    }

    /* Personalización del scrollbar en navegadores Webkit */
    ::-webkit-scrollbar {
        width: 8px;
    }

    ::-webkit-scrollbar-track {
        background: #f1f1f1;
    }

    ::-webkit-scrollbar-thumb {
        background: #888;
        border-radius: 4px;
    }

    ::-webkit-scrollbar-thumb:hover {
        background: #555;
    }
</style>

<!-- Contenido de pagina -->
<div class="container-fluid">
    <div class="p-2 text-center">
        <%
            List<Permiso> listaPermisos = (List) request.getSession().getAttribute("permisos");
            String errorMessage = (String) session.getAttribute("errorMessage");
            if (errorMessage != null) {
        %>
        <div class="alert alert-danger text-center" role="alert">
            <%= errorMessage%>
        </div>
        <%
                session.removeAttribute("errorMessage"); // Borra el mensaje después de mostrarlo
            }
        %>

        <div>
            <h1 class="h4 text-gray-900 mb-4">Almacen</h1>
        </div>
        <!-- Modal -->
        <div id="modalInfo" class="modal">
            <div class="modal-content">
                <span class="close">&times;</span>
                <h3>Información del Espacio</h3>
                <p id="infoEspacio"></p>
            </div>
        </div>
        <!-- Formulario incluido -->
        <div id="formAlmacen">
            <div class="formulario">
                <input type="number" id="slotInput" placeholder="Número de Slot" min="1" max="34">
                <input type="number" id="nivelInput" placeholder="Nivel" min="1" max="5">
                <input type="number" id="espacioInput" placeholder="Espacio" min="1" max="9">
                <label for="tipoEspacio">Tipo de espacio:</label>
                <select id="tipoEspacio">
                    <option value="Fijo">Fijo</option>
                    <option value="Dinámico">Dinámico</option>
                </select>
                <button onclick="marcarOcupado()">Marcar como Ocupado</button>
            </div>

            <div class="almacen">
                <div class="fila" id="fila1"></div>
                <div class="fila" id="fila2"></div>
                <div class="fila" id="fila3"></div>
                <div class="fila" id="fila4"></div>
            </div>
        </div>
    </div>
</div>

<script>
    // Referencia al modal
    const modal = document.getElementById("modalInfo");
    const modalContent = document.getElementById("infoEspacio");
    const closeModal = document.querySelector(".close");

    function crearSlot(numero, fila, esFijo = false, expandirPorDefecto = false) {
        let slot = document.createElement("div");
        slot.className = "slot";

        if (esFijo) {
            slot.classList.add("slot-fijo");
        }

        let detalleSlot = document.createElement("div");
        detalleSlot.className = "detalle-slot";
        let niveles = esFijo ? 5 : ((numero === 16 || numero === 17 || numero === 33 || numero === 34) ? 3 : 5);
        let espaciosPorNivel = esFijo ? 4 : 9;

        for (let l = niveles; l >= 1; l--) {
            let nivel = document.createElement("div");
            nivel.className = "nivel";
            nivel.dataset.nivel = l;
            nivel.textContent = `${l}`;

            for (let e = espaciosPorNivel; e >= 1; e--) {
                let espacio = document.createElement("div");
                espacio.className = "espacio";
                espacio.dataset.slot = numero;
                espacio.dataset.nivel = l;
                espacio.dataset.espacio = e;
                espacio.dataset.tipo = esFijo ? "Fijo" : "Dinámico";

                // Evento para abrir el modal con la información
                espacio.addEventListener("click", function (event) {
                    event.stopPropagation();
                    modalContent.innerHTML = "Slot-" + this.dataset.slot + "-Nivel-" + this.dataset.nivel +
                            "-Espacio-" + this.dataset.espacio + " (" + this.dataset.tipo + ")";
                    modal.style.display = "block";
                });

                nivel.appendChild(espacio);
            }

            detalleSlot.appendChild(nivel);
        }

        let titulo = document.createElement("strong");
        titulo.textContent = numero;

        slot.appendChild(detalleSlot);
        slot.appendChild(titulo);
        fila.appendChild(slot);

        if (expandirPorDefecto) {
            slot.classList.add("expanded");
        }

        slot.addEventListener("click", function (event) {
            event.stopPropagation();
            let slotsEnFila = fila.querySelectorAll(".slot");
            slotsEnFila.forEach(s => s.classList.remove("expanded"));
            slot.classList.add("expanded");
        });
    }

    closeModal.addEventListener("click", () => {
        modal.style.display = "none";
    });

    // Función para marcar un espacio como ocupado
    function marcarOcupado() {
        let slotNum = document.getElementById("slotInput").value;
        let nivelNum = document.getElementById("nivelInput").value;
        let espacioNum = document.getElementById("espacioInput").value;
        let tipoEspacio = document.getElementById("tipoEspacio").value; // Obtenemos el tipo seleccionado

        if (!slotNum || !nivelNum || !espacioNum) {
            alert("Por favor, ingrese todos los valores.");
            return;
        }

        // Seleccionamos el espacio según el tipo (Fijo o Dinámico)
        let espacio = document.querySelector('.espacio[data-slot="' + slotNum + '"][data-nivel="'
                + nivelNum + '"][data-espacio="' + espacioNum + '"][data-tipo="' + tipoEspacio + '"]');

        console.log("Buscando espacio: Slot " + slotNum + " Nivel " + nivelNum + " Espacio " + espacioNum + " Tipo: " + tipoEspacio);
        console.log("Elemento encontrado:", espacio);

        if (espacio) {
            espacio.classList.toggle("ocupado");
        } else {
            alert("No se encontró el espacio en el almacén. Verifica los valores ingresados.");
        }
    }


    window.addEventListener("click", function (event) {
        if (event.target === modal) {
            modal.style.display = "none";
        }
    });

    // Seleccionamos las filas
    const fila1 = document.getElementById("fila1");
    const fila2 = document.getElementById("fila2");
    const fila3 = document.getElementById("fila3");
    const fila4 = document.getElementById("fila4");

    // Crear slots en cada fila asegurando que el primero esté expandido
    for (let i = 1; i <= 20; i++)
        crearSlot(i, fila1, true, i === 1); // Solo el primer slot expandido

        crearSlot(0, fila2, false);
    for (let i = 1; i <= 15; i++)
        crearSlot(i, fila2, false, i === 1);
    for (let i = 16; i <= 17; i++)
        crearSlot(i, fila2, false);

        
        crearSlot(35, fila3, false);
    for (let i = 34; i >= 33; i--)
        crearSlot(i, fila3, false);
    for (let i = 32; i >= 18; i--)
        crearSlot(i, fila3, false, i === 18);

    for (let i = 40; i >= 21; i--)
        crearSlot(i, fila4, true, i === 40); // Solo el primer slot expandido

</script>
<%@include file="componentes/piePagina.jsp" %>
