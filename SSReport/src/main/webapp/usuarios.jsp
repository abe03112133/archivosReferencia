
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="logica.Usuarios.*"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/cabecera.jsp" %>

<!-- Contenido de pagina -->
<div class="container-fluid">

    <!-- Tabla -->
    <div class="card shadow mb-4">
        <div class="card-header py-3 d-flex justify-content-between align-items-center">
            <h6 class="m-0 font-weight-bold text-primary">Usuarios</h6>
            <a id="nuevoU" class="btn btn-success" href="nuevoUsuarioSV">
                <i class="fas fa-plus fa-sm text-white-50"></i> Nuevo Usuario
            </a>
        </div>

        <div class="card-body">



            <div class="table-responsive">
                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                    <thead>
                        <tr>
                            <th># Empleado</th>
                            <th>Nombre</th>
                            <th>Puesto</th>
                            <th>Ingreso</th>
                            <th>Status</th>
                            <th>Accion</th>
                        </tr>
                    </thead>
                    <%  List<Usuario> listaUsuarios = (List) request.getSession().getAttribute("listaU");
                    %>

                    <tbody>
                        <%
                            SimpleDateFormat sdf = new SimpleDateFormat("MMMM dd, yyyy");
                            for (Usuario emp : listaUsuarios) {%>
                        <tr>
                            <td><%=emp.getNoEmpleado()%></td>
                            <td><%= emp.getNombre() + " " + emp.getApellido()%></td>
                            <td><%=emp.getPuesto().getPuesto()%></td>
                            <td><%=sdf.format(emp.getIngreso())%></td>
                            <td><%= emp.isStatus() ? "Activo" : "Inactivo"%></td>
                            <td>
                                <div>
                                    <input type="hidden" name="idUsu" value="<%= emp.getIdEmpleado() %>"/>
                                    <a class="btn btn-primary btn-sm" style="width: 70%; cursor: pointer;" href="nuevoUsuarioSV?usu=<%= emp.getIdEmpleado() %>" >
                                        Editar &nbsp;<i class="fas fa-exclamation fa-sm text-white-50"></i>
                                    </a>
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