
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="logica.Produccion.Produccion"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.HashMap"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/cabecera.jsp" %>

<!-- Contenido de pagina -->
<div class="container-fluid">
    <div class="p-3">
        <%
            boolean error = false;
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM");
            String errorMessage = (String) session.getAttribute("errorMessage");
            if (errorMessage != null) {
                error = true;
        %>
        <div class="alert alert-danger text-center" role="alert">
            <%= errorMessage%>
        </div>
        <%
                session.removeAttribute("errorMessage"); // Borra el mensaje después de mostrarlo
            }
            List<Produccion> listaProducciones = (List) request.getSession().getAttribute("listaProducciones");
            String idEquipo = (String) session.getAttribute("id"); // Obtiene el parámetro como String
            String nombreEquipo = (String) session.getAttribute("Equipo"); // Obtiene el parámetro como String
            session.setAttribute("id", idEquipo);
            session.setAttribute("Equipo", nombreEquipo);
            Map<String, String> formularioDatos = (Map<String, String>) session.getAttribute("formularioDatos");
            if (formularioDatos == null) {
                formularioDatos = new HashMap<>();
            }
        %>

        <!-- Modal produccion -->    
        <div id="modalProduccionE" class="modal fade" tabindex="-1" aria-hidden="true" data-bs-backdrop="static" data-bs-keyboard="false">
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




        <div>
            <h1 class="h4 text-gray-900 mb-3">Nuevo Registro para <%= nombreEquipo%></h1>
        </div>
        <form id="formNuevoDato" class="user" action="datosSV" method="POST">
            <input type="hidden" id="idEquipo" name="idEquipo" value="<%= idEquipo%>" required>
            <input type="hidden" id="Usuario" name="Usuario" value="<%=user%>" required>
            <input type="hidden" id="Produccion" name="Produccion" required>

            <!-- Cabecera para los campos -->
            <div class="form-group row">
                <div class="col-sm-1 mb-1 mb-sm-0 mr-3">
                    <label><strong>Linea</strong></label>
                </div>
                <div class="col-sm-2 mb-1 mb-sm-0">
                    <label><strong>Largo</strong></label>
                </div>
                <div class="col-sm-2 mb-1 mb-sm-0">
                    <label><strong>Ancho</strong></label>
                </div>
                <div class="col-sm-2 mb-1 mb-sm-0">
                    <label><strong>Alto</strong></label>
                </div>
                <div class="col-sm-2 mb-1 mb-sm-0">
                    <label><strong>Peso</strong></label>
                </div>
                <div class="col-sm-2 mb-1 mb-sm-0">
                    <label><strong>  Temp. Salida</strong></label>
                </div>
            </div>

            <%
                for (int i = 1; i <= 8; i++) {
                    String largoStr = formularioDatos.getOrDefault("largo" + i, "");
                    String anchoStr = formularioDatos.getOrDefault("ancho" + i, "");
                    String altoStr = formularioDatos.getOrDefault("alto" + i, "");
                    String pesoStr = formularioDatos.getOrDefault("peso" + i, "");
                    String tempSalidaStr = formularioDatos.getOrDefault("temp" + i, "");
            %>
            <div class="form-group row">
                <div class="col-sm-1 mb-3 mb-sm-0">
                    <label><%= i%></label>
                </div>

                <div class="col-sm-2 mb-3 mb-sm-0">
                    <input type="text" class="form-control form-control-user" id="largo<%= i%>" name="largo<%= i%>" placeholder="Largo" value="<%= largoStr%>">
                </div>
                <div class="col-sm-2 mb-3 mb-sm-0">
                    <input type="text" class="form-control form-control-user" id="ancho<%= i%>" name="ancho<%= i%>" placeholder="Ancho" value="<%= anchoStr%>">
                </div>
                <div class="col-sm-2 mb-3 mb-sm-0">
                    <input type="text" class="form-control form-control-user" id="alto<%= i%>" name="alto<%= i%>" placeholder="Alto" value="<%= altoStr%>">
                </div>
                <div class="col-sm-2 mb-3 mb-sm-0">
                    <input type="text" class="form-control form-control-user" id="peso<%= i%>" name="peso<%= i%>" placeholder="Peso" value="<%= pesoStr%>">
                </div>
                <div class="col-sm-2 mb-3 mb-sm-0">
                    <input type="text" class="form-control form-control-user" id="temp<%= i%>" name="temp<%= i%>" placeholder="Temperatura Salida" value="<%= tempSalidaStr%>">
                </div>
                <div class="col-sm-2 mb-3 mb-sm-0">
                    <input type="hidden" class="form-control form-control-user" id="linea<%= i%>" name="linea<%= i%>" value="<%= i%>" >
                </div>
            </div>
            <% }%>
            <div class="d-flex justify-content-center mt-3">
                <button type="submit" id="btnGuardar" class="btn btn-secondary btn-lg px-5">
                    Guardar
                </button>
            </div>

        </form>
    </div>
</div>

<script>

    function abrirModal() {
        let modal = document.getElementById("modalProduccionE");
        $(modal).modal('show');
    }

    function cerrarModal() {
        let produccionSeleccionada = document.getElementById("Produccion").value;
        if (produccionSeleccionada) {
            let modal = document.getElementById("modalProduccionE");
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