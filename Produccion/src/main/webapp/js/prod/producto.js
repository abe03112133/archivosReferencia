/**
 * Muestra un modal para seleccionar un producto y devuelve una Promesa con el valor elegido.
 * Ejemplo de uso:
 *   mostrarModalProducto().then(producto => { console.log(producto); });
 */
function mostrarModalProducto() {
    return new Promise((resolve, reject) => {
        // Si el modal no existe, lo creamos dinámicamente
        if (!document.getElementById("productoModal")) {
            const modal = document.createElement("div");
            modal.id = "productoModal";
            modal.className = "modal";
            modal.style.cssText = `
                display:flex; position:fixed; top:0; left:0; width:100%; height:100%;
                background-color:rgba(0,0,0,0.5); justify-content:center; align-items:center; z-index:9999;
            `;
            modal.innerHTML = `
                <div style="background:white; padding:20px; border-radius:10px; width:300px; text-align:center;">
                    <h5>Seleccione un producto</h5>
                    <select id="productoSeleccion" class="formInput" style="width:100%; margin-bottom:15px;">
                        <option value="PBG">Bolillo Grande</option>
                        <option value="Telera">Telera</option>
                        <option value="Virginia">Virginia</option>
                        <option value="Integral">Bolillo Integral</option>
                        <option value="PBCH">Bolillo Chico</option>
                        <option value="Bollo">Bollito</option>
                        <option value="Artesanal">Baguette artesanal</option>
                        <option value="Multigrano">Baguette Multigrano</option>
                    </select>
                    <button id="btnProductoSeleccionar" class="btn btn-primary" style="margin-top:5px;">Aceptar</button>
                    <br><br>
                    <button id="btnProductoCancelar" class="btn btn-secondary">Cancelar</button>
                </div>
            `;
            document.body.appendChild(modal);
        }

        const modal = document.getElementById("productoModal");
        modal.style.display = "flex";

        const btnAceptar = modal.querySelector("#btnProductoSeleccionar");
        const btnCancelar = modal.querySelector("#btnProductoCancelar");

        const cerrarModal = () => (modal.style.display = "none");

        // Elimina listeners anteriores (para evitar múltiples ejecuciones)
        btnAceptar.onclick = null;
        btnCancelar.onclick = null;

        btnAceptar.onclick = () => {
            const producto = modal.querySelector("#productoSeleccion").value;
            cerrarModal();
            resolve(producto); // Devolvemos el producto seleccionado
        };

        btnCancelar.onclick = () => {
            cerrarModal();
            reject("cancelado"); // Si cancela, rechazamos la promesa
        };
    });
}
