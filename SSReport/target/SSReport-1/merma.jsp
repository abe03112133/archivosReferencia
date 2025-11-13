<%@page import="java.text.SimpleDateFormat"%>
<%@page import="logica.Produccion.Produccion"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/cabecera.jsp" %>

<div class="container-fluid">
    <div class="p-3">
        <%
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM");
            String errorMessage = (String) session.getAttribute("errorMessage");
            if (errorMessage != null) {
        %>
        <div class="alert alert-danger text-center" role="alert">
            <%= errorMessage%>
        </div>
        <%
                session.removeAttribute("errorMessage"); // Borra el mensaje después de mostrarlo
            }
            List<Produccion> listaProducciones = (List) request.getSession().getAttribute("listaProducciones");
        %>

        <!-- Modal produccion -->    
        <div id="modalProduccionM" class="modal fade" tabindex="-1" aria-hidden="true" data-bs-backdrop="static" data-bs-keyboard="false">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title">Seleccionar Producción</h5>
                        <button type="button" class="btn-close" id="btnCerrarModal" disabled onclick="cerrarModal()"></button>
                    </div>
                    <div class="modal-body">
                        <ul id="listaProdActiva" class="list-group">
                            <% if (listaProducciones != null && !listaProducciones.isEmpty()) {
                                    for (Produccion prod : listaProducciones) {%>
                            <li class="list-group-item" onclick="seleccionarProduccion(this,<%=prod.getIdProduccion()%>)">
                                <%=sdf.format(prod.getFecha()) + " - " + prod.getIdProducto().getNombre()%>
                            </li>
                            <% }
                            } else { %>
                            <li class="list-group-item text-muted">No hay producciones disponibles</li>
                                <% }%>
                        </ul>
                    </div>
                </div>
            </div>
        </div>

        <div class="d-flex justify-content-between align-items-center w-100">
            <h1 class="h4 text-gray-900 mb-4" style="white-space: nowrap;">
                <button type="button" class="btn-circle" id="bP" onclick="abrirModal()">✚</button>
                Producción:  <span id="prodActiva" style="white-space: nowrap;"></span>
            </h1>
        </div>                




        <h1 class="h4 text-gray-900 mb-3">Nuevo Registro de Merma</h1>

        <form id="formNuevoMerma" class="user" action="mermaSV" method="POST">
            <input type="hidden" id="Produccion" name="Produccion" required>
            <input type="hidden" id="Empleado" name="Empleado" value="<%= user%>" required>

            <div class="form-group row">
                <div class="col-sm-3 mb-3">
                    <label><strong>Piezas Deformes</strong></label>
                    <input type="text" class="form-control form-control-user" name="deforme" placeholder="Cantidad">
                </div>
                <div class="col-sm-3 mb-3">
                    <label><strong>Piezas Pegadas o Dobles</strong></label>
                    <input type="text" class="form-control form-control-user" name="pegadaOdoble" placeholder="Cantidad">
                </div>
                <div class="col-sm-3 mb-3">
                    <label><strong>Piezas Sin Corte</strong></label>
                    <input type="text" class="form-control form-control-user" name="sinCorte" placeholder="Cantidad">
                </div>
                <div class="col-sm-3 mb-3">
                    <label><strong>Piezas Arrugadas o Descongeladas</strong></label>
                    <input type="text" class="form-control form-control-user" name="arrugadoDescongelado" placeholder="Cantidad">
                </div>
            </div>

            <div class="form-group row">
                <div class="col-sm-3 mb-3">
                    <label><strong>Piezas Abiertas</strong></label>
                    <input type="text" class="form-control form-control-user" name="abierto" placeholder="Cantidad">
                </div>
                <div class="col-sm-3 mb-3">
                    <label><strong>Piezas Medidas en area de Horno</strong></label>
                    <input type="text" class="form-control form-control-user" name="mediciones" placeholder="Cantidad">
                </div>
                <div class="col-sm-3 mb-3">
                    <label><strong>Piezas Doradas</strong></label>
                    <input type="text" class="form-control form-control-user" name="dorado" placeholder="Cantidad">
                </div>
                <div class="col-sm-3 mb-3">
                    <label><strong>Piezas que caen al Piso</strong></label>
                    <input type="text" class="form-control form-control-user" name="piso" placeholder="Cantidad">
                </div>
            </div>

            <div class="form-group row">
                <div class="col-sm-3 mb-3">
                    <label><strong>Masa</strong></label>
                    <input type="text" class="form-control form-control-user" name="masa" placeholder="Cantidad">
                </div>
                <div class="col-sm-3 mb-3">
                    <label><strong>Piezas pegadas en charolas</strong></label>
                    <input type="text" class="form-control form-control-user" name="charolas" placeholder="Cantidad">
                </div>
                <div class="col-sm-3 mb-3">
                    <label><strong>Errores de Producción</strong></label>
                    <input type="text" class="form-control form-control-user" name="produccion" placeholder="Cantidad">
                </div>
                <div class="col-sm-3 mb-3">
                    <label><strong>Otro</strong></label>
                    <input type="text" class="form-control form-control-user" name="otro" placeholder="Cantidad">
                </div>
            </div>

            <div class="form-group">
                <label><strong>Observaciones</strong></label>
                <textarea class="form-control" name="observacion" rows="3" placeholder="Detalles adicionales..."></textarea>
            </div>

            <div class="d-flex justify-content-center mt-3">
                <button type="submit" class="btn btn-secondary btn-lg px-5">Guardar</button>
            </div>
        </form>
    </div>
</div>

<script>

    function abrirModal() {
        let modal = document.getElementById("modalProduccionM");
        $(modal).modal('show');
    }

    function cerrarModal() {
        let produccionSeleccionada = document.getElementById("Produccion").value;
        if (produccionSeleccionada) {
            let modal = document.getElementById("modalProduccionM");
            $(modal).modal('hide');
        }
    }

    function seleccionarProduccion(elemento, idProd) {
        document.getElementById("prodActiva").textContent = elemento.textContent;
        document.getElementById("Produccion").value = idProd;

        // Ahora sí permitimos cerrar el modal
        cerrarModal();
    }

    document.addEventListener("DOMContentLoaded", function () {
        let prodActiva = document.getElementById("prodActiva").textContent.trim();
        if (!prodActiva) {
            abrirModal();
        }
    });
</script>


<%@include file="componentes/piePagina.jsp" %>
