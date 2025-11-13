
<%@page import="logica.Produccion.Producto"%>
<%@page import="logica.Usuarios.*"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/cabecera.jsp" %>

<!-- Contenido de pagina -->
<div class="container-fluid">
    <%
        List<Producto> listProducto = (List<Producto>) request.getAttribute("listProducto");

        String errorMessage = (String) session.getAttribute("errorMessage");
        String successMessage = (String) session.getAttribute("successMessage");
        if (errorMessage != null) {
    %>
    <div class="alert alert-danger text-center" role="alert">
        <%= errorMessage%>
    </div>
    <% session.removeAttribute("errorMessage"); // Borra el mensaje después de mostrarlo
        } %>

    <% 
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
                <a id="nuevaProd" class="btn btn-success" href="producto.jsp" >
                    <i class="fas fa-plus fa-sm text-white-50"></i>  Nuevo Producto</a>
            </div>


            <div class="table-responsive">
                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                    <thead>
                        <tr>
                            <th>Codigo</th>
                            <th>Producto</th>
                            <th>Abrev</th>
                            <th>Accion</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            for (Producto prod : listProducto) {%>
                        <tr>
                            <td><%=prod.getCodigo()%></td>
                            <td><%=prod.getNombre()%></td>
                            <td><%= prod.getCodNombre()%></td>
                            <td>
                                <div>
                                    <input type="hidden" name="p" value="<%= prod.getCodigo()%>">
                                    <a href="productoSV?c=<%= prod.getCodigo()%>" class="btn btn-primary btn-sm" 
                                       style="width: 70%;">Editar</a>
                                </div>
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