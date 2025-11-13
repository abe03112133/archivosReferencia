<%@page import="logica.Usuarios.Permiso"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">

    <head>

        <meta charset="utf-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
        <meta name="description" content="">
        <meta name="author" content="">

        <title>Procesadora</title>

        <!-- Custom fonts for this template-->
        <link href="assets/vendor/fontawesome-free/css/all.min.css" rel="stylesheet" type="text/css">
        <link
            href="https://fonts.googleapis.com/css?family=Nunito:200,200i,300,300i,400,400i,600,600i,700,700i,800,800i,900,900i"
            rel="stylesheet">

        <!-- Custom styles for this template-->
        <link href="assets/css/sb-admin-2.min.css" rel="stylesheet">
        <link href="assets/css/keypad.css" rel="stylesheet">
        <!-- Custom styles for this page -->
        <link href="assets/vendor/datatables/dataTables.bootstrap4.min.css" rel="stylesheet">
        <script src="assets/js/xlsx.full.min.js"></script>
    </head>

    <body id="page-top">

        <!-- Validar login -->
        <%
            String user = (String) request.getSession().getAttribute("usuario");
            if (user == null) {
                response.sendRedirect("login.jsp");
                return; // Detén la ejecución después de la redirección
            }

            boolean PBatidoras = false;
            boolean POperador = false;
            boolean PAcomodador = false;
            boolean PSurtidor = false;
            boolean PKonig = false;
            boolean PMechaterm = false;
            boolean PCalidad = false;
            boolean PDescarga = false;
            boolean PAdmin = false;
            boolean PAcceso = false;

            List<Permiso> listaPermisosUsu = (List) request.getSession().getAttribute("listaPermisos");

            if (listaPermisosUsu != null) {
                for (Permiso permiso : listaPermisosUsu) {
                    int rol = permiso.getIdPermiso();
                    if (rol == 8) {
                        PAdmin = true;
                    }
                    if (rol == 4) {
                        PAcomodador = true;
                        PSurtidor = true;
                        PDescarga = true;
                        PAdmin = true;
                    }
                    if (rol == 1) {
                        POperador = true;
                    }
                    if (rol == 2) {
                        PAcomodador = true;
                    }
                    if (rol == 3) {
                        PSurtidor = true;
                    }
                    if (rol == 5) {
                        PKonig = true;
                    }
                    if (rol == 6) {
                        PMechaterm = true;
                    }
                    if (rol == 7) {
                        PCalidad = true;
                    }
                    if (rol == 9) {
                        PBatidoras = true;
                    }
                }
                if (PBatidoras) {
                    response.sendRedirect("nuevoLoteSV");
                    return;
                }
            }
        %>


        <!-- Page Wrapper -->
        <div id="wrapper">
            <!-- Sidebar -->
            <ul class="navbar-nav bg-gradient-primary sidebar sidebar-dark accordion" id="accordionSidebar">

                <!-- Sidebar - Brand -->
                <a class="sidebar-brand d-flex align-items-center justify-content-center" href="#">
                    <div class="sidebar-brand-icon">
                        <i class="fas fa-solid fa-industry"></i>
                    </div>
                    <div class="sidebar-brand-text mx-3">PPA</div>
                </a>

                <!-- Divider -->
                <hr class="sidebar-divider my-0">

                <!-- Nav Item - Dashboard -->
                <li class="nav-item active">
                    <a class="nav-link" href="dashboard.jsp">
                        <i class="fas fa-fw fa-tachometer-alt"></i>
                        <span>Inicio</span></a>
                </li>

                <!-- Divider -->
                <hr class="sidebar-divider">

                <!-- Heading -->
                <div class="sidebar-heading">
                    Produccion
                </div>
                <% if (PAdmin) { %>
                <li class="nav-item">
                    <a class="nav-link" href="ProduccionSV">
                        <i class="fas fa-fw fa-file"></i>
                        <span>Administrar</span></a>
                </li><% } %>
                <% if (PBatidoras) { %>
                <li class="nav-item">
                    <a class="nav-link" href="nuevoLoteSV">
                        <i class="fas fa-fw fa-blender"></i>
                        <span>Preparacion</span></a>
                </li><% } %>
                <li class="nav-item">
                    <a class="nav-link collapsed" href="" data-toggle="collapse" data-target="#collapseDatos"
                       aria-expanded="true" aria-controls="collapseDatos">
                        <i class="fas fa-solid fa-pencil-alt"></i>
                        <span>Equipos</span>
                    </a>
                    <div id="collapseDatos" class="collapse" aria-labelledby="headingUtilities"
                         data-parent="#accordionSidebar">
                        <div class="bg-white py-2 collapse-inner rounded">
                            <h6 class="collapse-header">Registros:</h6>
                            <% if (PAcceso) { %> <a class="collapse-item" href="datosSV?equipo=Divisora">Divisora</a><% } %>
                            <% if (PAcceso) { %> <a class="collapse-item" href="datosSV?equipo=Formadora">Formadora</a><% } %>
                            <% if (PAcceso) { %> <a class="collapse-item" href="datosSV?equipo=Horno">Horno</a><% } %>
                            <% if (PAcceso) { %> <a class="collapse-item" href="datosSV?equipo=Enfriador">Enfriador</a><% } %>
                            <% if (PAcceso) { %> <a class="collapse-item" href="datosSV?equipo=Congelador">Congelador</a><% } %>
                        </div>
                    </div>
                </li>
                <li class="nav-item">
                    <a class="nav-link collapsed" href="" data-toggle="collapse" data-target="#collapseCalidad"
                       aria-expanded="true" aria-controls="collapseCalidad">
                        <i class="fas fa-solid fa-pencil-alt"></i>
                        <span>Calidad</span>
                    </a>
                    <div id="collapseCalidad" class="collapse" aria-labelledby="headingUtilities"
                         data-parent="#accordionSidebar">
                        <div class="bg-white py-2 collapse-inner rounded">
                            <h6 class="collapse-header">Registros:</h6>
                            <% if (PAcceso) { %> <a class="collapse-item" href="mermaSV?op=listar">Merma</a><% } %>
                            <% if (PAcceso) { %> <a class="collapse-item" href="datosSV?equipo=Calidad">Revision</a><% } %>
                        </div>
                    </div>
                </li>
                <% if (PAdmin) { %>
                <li class="nav-item">
                    <a class="nav-link" href="almacen.jsp">
                        <i class="fas fa-fw fa-box"></i>
                        <span>Almacen</span></a>
                </li>

                <!-- Divider -->
                <hr class="sidebar-divider">

                <!-- Heading -->
                <div class="sidebar-heading">
                    Panel
                </div>

                <li class="nav-item">
                    <a class="nav-link" href="UsuariosSV">
                        <i class="fas fa-fw fa-user"></i>
                        <span>Usuarios</span></a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="productoSV">
                        <i class="fas fa-fw fa-user"></i>
                        <span>Productos</span></a>
                </li>
                <!-- Divider -->
                <hr class="sidebar-divider d-none d-md-block">
                <% }%>
                <!-- Sidebar Toggler (Sidebar) -->
                <div class="text-center d-none d-md-inline">
                    <button class="rounded-circle border-0" id="sidebarToggle"></button>
                </div>


            </ul>
            <!-- End of Sidebar -->

            <!-- Content Wrapper -->
            <div id="content-wrapper" class="d-flex flex-column">
                <!-- Main Content -->
                <div id="content">
                    <!-- Topbar -->
                    <nav class="navbar navbar-expand navbar-light bg-white topbar mb-1 static-top shadow">

                        <!-- Sidebar Toggle (Topbar) -->
                        <button id="sidebarToggleTop" class="btn btn-link d-md-none rounded-circle mr-3">
                            <i class="fa fa-bars"></i>
                        </button>
                        <!-- Topbar Navbar -->
                        <ul class="navbar-nav ml-auto">

                            <div class="topbar-divider d-none d-sm-block"></div>

                            <!-- Nav Item - User Information -->
                            <li class="nav-item dropdown no-arrow">
                                <a class="nav-link dropdown-toggle" href="#" id="userDropdown" role="button"
                                   data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
                                    <span class="mr-2 d-none d-lg-inline text-gray-600 small"><%=request.getSession().getAttribute("nombreC")%></span>
                                    <img class="img-profile rounded-circle"
                                         src="assets/img/undraw_profile.svg">
                                </a>
                                <!-- Dropdown - User Information -->
                                <div class="dropdown-menu dropdown-menu-right shadow animated--grow-in"
                                     aria-labelledby="userDropdown">
                                    <a class="dropdown-item" href="#">
                                        <i class="fas fa-cogs fa-sm fa-fw mr-2 text-gray-400"></i>
                                        Perfil
                                    </a>
                                    <div class="dropdown-divider"></div>
                                    <a class="dropdown-item" href="#" data-toggle="modal" onclick="guardarValores(); $('#logoutModal').modal('show');" data-target="#logoutModal">
                                        <i class="fas fa-sign-out-alt fa-sm fa-fw mr-2 text-gray-400"></i>
                                        Salir
                                    </a>
                                </div>
                            </li>

                        </ul>

                    </nav>
                    <!-- End of Topbar -->
