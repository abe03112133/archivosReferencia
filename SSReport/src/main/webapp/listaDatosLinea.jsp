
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
            List<DatoLinea> listaDatos = (List) request.getSession().getAttribute("listaD");
            SimpleDateFormat sdf = new SimpleDateFormat("MMMM dd, yyyy");
            String idEquipoParam = request.getParameter("idEquipo");
            String nombreEquipo = "";
            for (DatoLinea eq : listaDatos) {
                if (eq.getEquipo().getIdEquipo() == Integer.parseInt(idEquipoParam)) {
                    nombreEquipo = eq.getEquipo().getNombreEquipo();
                    break; // Salir del ciclo después de encontrar el equipo
                }
            }

            session.setAttribute("id", idEquipoParam);
            session.setAttribute("Equipo", nombreEquipo);
        %>

        <div class="card-header mb-2 py-3 d-flex justify-content-between align-items-center">
            <h6 class="m-0 font-weight-bold text-primary" style="font-size: 1.25rem; padding: 0.5rem 1rem;">Datos por Línea de <%= nombreEquipo%> </h6>
            <a href="datosSV?equipo=Nuevo" class="btn btn-success" style="font-size: 1.25rem; padding: 0.5rem 1rem;">
                <i class="fas fa-plus fa-sm text-white-50"></i> Agregar
            </a>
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

            <!-- Filtro por Línea -->
            <form id="filtroLineaForm" class="form-inline">
                <div class="form-group row">
                    <label for="lineaFiltro" class="col-sm-3 col-form-label text-left">Línea:</label>
                    <div class="col-sm-9 mb-3 mb-sm-0">
                        <div class="input-group">
                            <input type="number" id="lineaFiltro" class="form-control" min="1" max="8" size="3" />
                            <div class="input-group-append">
                                <button type="button" class="btn btn-primary" onclick="filtrarLinea()">
                                    <i class="fas fa-search fa-sm text-white-50"></i>
                                </button>
                            </div>
                        </div>
                    </div>
                </div>
            <button type="button" class="btn btn-secondary ml-1" onclick="quitarFiltro()">
                <i class="fas fa-times fa-sm text-white-50"></i>
            </button>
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
                            <th>Largo</th>
                            <th>Ancho</th>
                            <th>Alto</th>
                            <th>Peso</th>
                            <th>TempSalida</th>
                            <th>Linea</th>
                            <th>Usuario</th>
                        </tr>
                    </thead>

                    <tbody>
                        <% for (DatoLinea dato : listaDatos) {%>
                        <tr>
                            <td><%=sdf.format(dato.getIdProduccion().getFecha())%></td>
                            <td><%=dato.getIdProduccion().getIdProducto().getCodNombre() %></td>
                            <td><%=dato.getHoraRevision()%></td>
                            <td><%=dato.getLargo()%></td>
                            <td><%=dato.getAncho()%></td>
                            <td><%=dato.getAlto()%></td>
                            <td><%=dato.getPeso()%></td>
                            <td><%=dato.getTemSalida()%></td>
                            <td><%=dato.getNoLinea().getNoLinea()%></td>
                            <td><%=dato.getIdEmpleado().getNombre() + " " + dato.getIdEmpleado().getApellido()%></td>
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