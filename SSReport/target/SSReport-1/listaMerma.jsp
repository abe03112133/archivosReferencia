
<%@page import="logica.Produccion.Merma"%>
<%@page import="logica.Produccion.Produccion"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="logica.Usuarios.*"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/cabecera.jsp" %>

<!-- Contenido de pagina -->
<div class="container-fluid">
    <!-- Modal -->
    <div class="modal fade" id="observacionModal" tabindex="-1" role="dialog" aria-labelledby="observacionModalLabel" aria-hidden="true">
        <div class="modal-dialog" role="document">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="observacionModalLabel">Observación</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                        <span aria-hidden="true">&times;</span>
                    </button>
                </div>
                <div class="modal-body" id="observacionText">
                    <!-- Aquí se mostrará la observación -->
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-dismiss="modal">Cerrar</button>
                </div>
            </div>
        </div>
    </div>



    <%
        List<Merma> listMerma = (List) request.getSession().getAttribute("listMerma");
        SimpleDateFormat sdf = new SimpleDateFormat("MMMM dd, yyyy");
        String errorMessage = (String) session.getAttribute("errorMessage");
        if (errorMessage != null) {
    %>
    <div class="alert alert-danger text-center" role="alert">
        <%= errorMessage%>
    </div>
    <% session.removeAttribute("errorMessage"); // Borra el mensaje después de mostrarlo
        } %>

    <% String successMessage = (String) session.getAttribute("successMessage");
        if (successMessage != null) {%>
    <div class="alert alert-success text-center">
        <%= successMessage%>
    </div>
    <% session.removeAttribute("successMessage");
        } %>

    <div class="card shadow mb-4">
        <div class="card-body">
            <div class="card-header mb-2 py-3 d-flex justify-content-between align-items-center">
                <a id="nuevoR" class="btn btn-success" href="mermaSV?op=nuevo">
                    <i class="fas fa-plus fa-sm text-white-50"></i>  Nuevo Registro</a>

                <!-- Filtro por Fecha -->
                <form id="filtroFechaForm" class="form-inline">
                    <div class="form-group row">
                        <label for="fechaFiltro" class="col-sm-3 col-form-label text-left">Fecha:</label>
                        <div class="col-sm-9 mb-3 mb-sm-0">
                            <div class="input-group">
                                <input type="date" id="fechaFiltro" class="form-control" />
                                <div class="input-group-append">
                                    <button type="button" class="btn btn-primary" onclick="filtrarPorFecha()">
                                        <i class="fas fa-search fa-sm text-white-50"></i>
                                    </button>
                                </div>
                            </div>
                        </div>
                    </div>
                    <input type="hidden" id="lineaFiltro" class="form-control"/>
                    <button type="button" class="btn btn-secondary ml-1" onclick="quitarFiltro()">
                        <i class="fas fa-times fa-sm text-white-50"></i>
                    </button>
                </form>
                <% if (PDescarga) { %><button id="exportarExcel" class="btn btn-primary">
                    <i class="fas fa-download fa-sm text-white-50" onclick="exportarAExcel()"></i> Exportar a Excel</button><% } %>

            </div>


            <div class="table-responsive">
                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                    <thead>
                        <tr>
                            <th>Fecha</th>
                            <th>Producto</th>
                            <th>Deformes</th>
                            <th>Dobles</th>
                            <th>SinCorte</th>
                            <th>Descongelado</th>
                            <th>Abierto</th>
                            <th>Mediciones</th>
                            <th>Dorado</th>
                            <th>Suelo</th>
                            <th>Charolas</th>
                            <th>Produccion</th>
                            <th>Masa</th>
                            <th>Otros</th>
                            <th>Total</th>
                            <th>Comentarios</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            for (Merma merma : listMerma) {%>
                        <tr>
                            <td><%=sdf.format(merma.getIdProduccion().getFecha())%></td>
                            <td><%=merma.getIdProduccion().getIdProducto().getNombre()%></td>
                            <td><%=merma.getDeforme()%></td>
                            <td><%=merma.getPegadaOdoble()%></td>
                            <td><%=merma.getSinCorte()%></td>
                            <td><%=merma.getArrugadoDescongelado()%></td>
                            <td><%=merma.getAbierto()%></td>
                            <td><%=merma.getMediciones()%></td>
                            <td><%=merma.getDorado()%></td>
                            <td><%=merma.getPiso()%></td>
                            <td><%=merma.getCharolas()%></td>
                            <td><%=merma.getProduccion()%></td>
                            <td><%=merma.getMasa()%></td>
                            <td><%=merma.getOtro()%></td>
                            <td><%=merma.getTotal()%></td>
                            <td><button type="button" class="btn btn-link" onclick="mostrarObservacion('<%= merma.getObservacion() %>')">Ver</button></td>

                        </tr>
                        <% }%>

                    </tbody>
                </table>
            </div>
        </div>
    </div>

</div>


<%@include file="componentes/piePagina.jsp" %>