<%@page import="java.text.SimpleDateFormat"%>
<%@page import="logica.Usuarios.Usuario"%>
<%@page import="logica.Usuarios.Permiso"%>
<%@page import="logica.Usuarios.PuestoEmpleado"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="componentes/cabecera.jsp" %>

<div class="container-fluid">
    <div class="p-5 text-center">
        <%
            Usuario usua = (Usuario) request.getSession().getAttribute("usua");
            List<Permiso> listaPermisos = (List) request.getSession().getAttribute("permisos");
            List<PuestoEmpleado> listaPuestos = (List) request.getSession().getAttribute("puestos");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");  // Definimos el formato

            String fechaFormateada = "";
            if (usua != null && usua.getIngreso() != null) {
                try {
                    // Intentamos parsear la fecha y formatearla
                    fechaFormateada = sdf.format(usua.getIngreso());
                } catch (Exception e) {
                    e.printStackTrace(); // Maneja excepciones si ocurre un error
                }
            }
            String errorMessage = (String) session.getAttribute("errorMessage");

            // Mostrar el mensaje de error si existe
            if (errorMessage != null) {
        %>
        <div class="alert alert-danger text-center" role="alert">
            <%= errorMessage%>
        </div>
        <%
                session.removeAttribute("errorMessage");
            }
        %>

        <div>
            <h1 class="h4 text-gray-900 mb-4">Datos de nuevo Usuario</h1>
        </div>

        <div class="row justify-content-center">
            <div class="col-md-10">
                <form class="user" action="nuevoUsuarioSV" method="POST">
                    <div class="row">
                        <!-- Columna izquierda -->
                        <div class="col-md-6">
                            <!-- Número de Empleado -->
                            <div class="form-group">
                                <label for="noEmpleado" class="text-left"># Empleado</label>
                                <input type="number" class="form-control form-control-user" id="noEmpleado"
                                       name="noEmpleado" placeholder="# Empleado" value="<%= (usua != null ? usua.getNoEmpleado() : "")%>" required>
                                <input type="hidden" class="form-control form-control-user" id="idEmpleado"
                                       name="idEmpleado" value="<%= (usua != null ? usua.getIdEmpleado() : "")%>">
                            </div>

                            <!-- Fecha de Ingreso -->
                            <div class="form-group">
                                <label for="fechaI" class="text-left">Fecha de Ingreso</label>
                                <input type="date" class="form-control form-control-user"
                                       name="fechaI" id="fechaI" value="<%= fechaFormateada%>" required>
                            </div>
                        </div>

                        <!-- Columna derecha -->
                        <div class="col-md-6">
                            <!-- Nombre -->
                            <div class="form-group">
                                <label for="nombre" class="text-left">Nombre</label>
                                <input type="text" class="form-control form-control-user" id="nombre"
                                       name="nombre" placeholder="Nombre" value="<%= (usua != null ? usua.getNombre() : "")%>" required>
                            </div>

                            <!-- Apellido -->
                            <div class="form-group">
                                <label for="apellido" class="text-left">Apellido</label>
                                <input type="text" class="form-control form-control-user" id="apellido"
                                       name="apellido" placeholder="Apellido" value="<%= (usua != null ? usua.getApellido() : "")%>" required>
                            </div>
                        </div>
                    </div>

                    <hr>

                    <!-- Puesto -->
                    <div class="form-group row">
                        <label for="puesto" class="col-sm-3 col-form-label text-left">Puesto</label>
                        <div class="col-sm-6">
                            <select class="form-control" id="puesto" name="puesto" required>
                                <option value="" disabled selected>Selecciona un puesto</option>
                                <%
                                    if (listaPuestos != null) {
                                        for (PuestoEmpleado p : listaPuestos) {
                                %>
                                <option value="<%= p.getIdPuesto()%>"><%= p.getPuesto()%></option>
                                <%
                                        }
                                    }
                                %>
                            </select>
                        </div>
                    </div>

                    <!-- Permisos en 2 columnas -->
                    <div class="form-group row">
                        <label class="col-sm-3 col-form-label text-left">Permisos</label>
                        <div class="col-sm-6 text-left">
                            <div class="row">
                                <%
                                    if (listaPermisos != null) {
                                        for (int i = 0; i < listaPermisos.size(); i++) {
                                            Permiso permiso = listaPermisos.get(i);
                                %>
                                <div class="col-md-6">
                                    <div class="form-check">
                                        <input class="form-check-input" type="checkbox"
                                               name="permisos" value="<%= permiso.getIdPermiso()%>" id="permiso_<%= permiso.getIdPermiso()%>">
                                        <label class="form-check-label" for="permiso_<%= permiso.getIdPermiso()%>">
                                            <%= permiso.getNombre()%>
                                        </label>
                                    </div>
                                </div>
                                <%
                                        }
                                    }
                                %>
                            </div>
                        </div>
                    </div>

                    <!-- Contraseña -->
                    <div class="form-group row">
                        <label for="contrasenia" class="col-sm-3 col-form-label text-left">Contraseña</label>
                        <div class="col-sm-6">
                            <input type="text" class="form-control form-control-user"
                                   name="contrasenia" id="contrasenia" placeholder="Contraseña" value="<%= (usua != null ? usua.getContrasena() : "")%>" required>
                        </div>
                    </div>

                    <!-- Botón -->
                    <div class="form-group row justify-content-center mt-4">
                        <div class="col-sm-6">
                            <button class="btn btn-primary btn-user btn-block" type="submit">
                                Guardar
                            </button>
                        </div>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <%@include file="componentes/piePagina.jsp" %>
