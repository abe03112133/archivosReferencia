
<%@page import="logica.Produccion.Lote"%>
<%@page import="logica.Produccion.DatoLinea"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/cabecera.jsp" %>

<!-- Contenido de pagina -->
<div class="container-fluid">
    <!-- Tabla -->
    <div class="card shadow mb-4">
        <%
            List<Lote> lotes = (List) request.getSession().getAttribute("listaLotes");
            SimpleDateFormat sdf = new SimpleDateFormat("MMMM dd, yyyy");
            
        %>

        <div class="card-header mb-2 py-3 d-flex justify-content-between align-items-center">
            <h6 class="m-0 font-weight-bold text-primary" style="font-size: 1.25rem; padding: 0.5rem 1rem;">Lotes</h6>
            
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
            </form>

           
            <% if (PDescarga) { %><button id="exportarExcel" class="btn btn-primary"  onclick="exportarAExcel()">
                <i class="fas fa-download fa-sm text-white-50"></i> Exportar a Excel</button><% } %>
        </div>

        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-bordered" id="dataTable" width="99%" cellspacing="0">
                    <thead>
                        <tr>
                            <th>Fecha</th>
                            <th>Producto</th>
                            <th>Hora</th>
                            <th>Silo</th>
                            <th>Harina</th>
                            <th>Azucar</th>
                            <th>batidora</th>
                            <th>horaInicioBatido</th>
                            <th>tempHarina</th>
                            <th>tempAgua</th>
                            <th>cantAgua</th>
                            <th>horaFinalBatido</th>
                            <th>tempFinal</th>
                            <th>Usuario</th>
                        </tr>
                    </thead>

                    <tbody>
                        <% for (Lote l : lotes) {%>
                        <tr>
                            <td><%=sdf.format(l.getIdProduccion().getFecha())%></td>
                            <td><%=l.getIdProduccion().getIdProducto().getCodNombre() %></td>
                            <td><%=l.getHoraDescarga() %></td>
                            <td><%=l.getSilo() %></td>
                            <td><%=l.getHarina() %></td>
                            <td><%=l.getAzucar() %></td>
                            <td><%=l.getBatidora() %></td>
                            <td><%=l.getHoraInicioBatido() %></td>
                            <td><%=l.getTempHarina() %></td>
                            <td><%=l.getTempAgua() %></td>
                            <td><%=l.getCantAgua() %></td>
                            <td><%=l.getHoraFinalBatido() %></td>
                            <td><%=l.getTempFinal() %></td>
                            <td><%=l.getIdEmpleado().getNombre() + " " + l.getIdEmpleado().getApellido()%></td>
                        </tr>
                        <% }%>

                    </tbody>
                </table>
            </div>
        </div>
    </div>


</div>
                        
<script>

</script>






<%@include file="componentes/piePagina.jsp" %>