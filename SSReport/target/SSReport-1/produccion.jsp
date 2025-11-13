
<%@page import="logica.Produccion.Producto"%>
<%@page import="logica.Produccion.Produccion"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="logica.Usuarios.*"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/cabecera.jsp" %>

<!-- Contenido de pagina -->
<div class="container-fluid">
    <%  List<Produccion> listProduccion = (List) request.getSession().getAttribute("listProduccion");
        List<Producto> listProducto = (List) request.getSession().getAttribute("listProducto");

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


    <!-- Tabla -->
    <div class="card shadow mb-4">
        <div class="card-body">
            <div class="card-header mb-2 py-3 d-flex justify-content-between align-items-center">
                <button id="nuevaProd" class="btn btn-success" data-toggle="modal" data-target="#nuevoProductoModal">
                    <i class="fas fa-plus fa-sm text-white-50"></i>  Nueva Producción</button>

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



                <!-- Modal -->
                <div class="modal fade" id="nuevoProductoModal" tabindex="-1" role="dialog" aria-labelledby="nuevoProductoModalLabel" aria-hidden="true">
                    <div class="modal-dialog" role="document">
                        <div class="modal-content">
                            <div class="modal-header">
                                <h5 class="modal-title" id="nuevoProductoModalLabel">Agregar Nueva Producción</h5>
                                <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                    <span aria-hidden="true">&times;</span>
                                </button>
                            </div>
                            <div class="modal-body">
                                <!-- Formulario dentro del modal -->
                                <form id="formNuevaProduccion" method="POST" action="ProduccionSV">
                                    <div class="form-group">
                                        <label for="fechaProduccion">Fecha de Producción:</label>
                                        <input type="date" id="fechaProduccion" name="fechaProduccion" class="form-control" required />
                                    </div>

                                    <div class="form-group">
                                        <label for="producto">Producto:</label>
                                        <select id="producto" name="codProducto" class="form-control" required>
                                            <option value="" disabled selected>Seleccionar producto</option>
                                            <%
                                                if (listProducto != null) {
                                                    for (Producto producto : listProducto) {
                                            %>
                                            <option value="<%= producto.getCodigo()%>" >  <%= producto.getNombre()%>  </option>
                                            <%
                                                    }
                                                }
                                            %>
                                        </select>
                                    </div>

                                    <button type="submit" class="btn btn-primary">Agregar Producción</button>
                                    <button type="button" class="btn btn-secondary" data-dismiss="modal">Cancelar</button>
                                </form>
                            </div>
                        </div>
                    </div>
                </div>

            </div>


            <div class="table-responsive">
                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                    <thead>
                        <tr>
                            <th>Fecha</th>
                            <th>Produccion</th>
                            <th>Producto</th>
                            <th>Status</th>
                            <th>Accion</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            SimpleDateFormat sdf = new SimpleDateFormat("MMMM dd, yyyy");
                            for (Produccion prod : listProduccion) {%>
                        <tr>
                            <td><%=sdf.format(prod.getFecha())%></td>
                            <td><%=prod.getIdProduccion()%></td>
                            <td><%=prod.getIdProducto().getNombre()%></td>
                            <td><%= prod.isEstado() ? "Activa" : "Terminada"%></td>

                            <td>
                                <form action="nuevoPolveoSV" method="GET" style="display:inline;">
                                    <input type="hidden" name="idProduccion" value="<%= prod.getIdProduccion()%>"/>
                                    <input type="hidden" name="accion" value="ver"/>
                                    <button type="submit" class="btn btn-info btn-sm" style="">
                                        Ver  &nbsp;&nbsp; <i class="fas fa-eye fa-sm text-white-50"></i>
                                    </button>
                                </form>
                                    <%if (prod.isEstado()) {%> 
                                <form action="ProduccionSV" method="POST" style="display:inline;">
                                    <input type="hidden" name="idProduccion" value="<%= prod.getIdProduccion()%>"/>
                                    <input type="hidden" name="accion" value="terminar"/>
                                    <button type="submit" class="btn btn-danger btn-sm" style="cursor: pointer;">
                                        Terminar &nbsp;<i class="fas fa-exclamation fa-sm text-white-50"></i>
                                    </button>
                                </form>
                                <%}%> 
                            </td>

                        </tr>
                        <% }%>

                    </tbody>
                </table>
            </div>
        </div>
    </div>

</div>




<%@include file="componentes/piePagina.jsp" %>