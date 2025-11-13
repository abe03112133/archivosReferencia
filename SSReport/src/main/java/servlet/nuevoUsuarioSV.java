/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlet;

import controladora.ControladoraLogicaJPA;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.Usuarios.*;

/**
 *
 * @author g_mdz
 */
@WebServlet(name = "nuevoUsuarioSV", urlPatterns = {"/nuevoUsuarioSV"})
public class nuevoUsuarioSV extends HttpServlet {

    ControladoraLogicaJPA controladora = new ControladoraLogicaJPA();

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession miSesion = request.getSession();
        String usuStr = request.getParameter("usu");

        // Verificamos si 'usuStr' es null
        if (usuStr != null && !usuStr.isEmpty()) {
            try {
                int usu = Integer.parseInt(usuStr);
                Usuario usuario = controladora.buscarUsuario(usu); // Esto debe retornar el objeto Usuario
                if (usuario != null) {
                    miSesion.setAttribute("usua", usuario);
                } else {
                    miSesion.setAttribute("errorMessage", "El usuario no fue encontrado.");
                }
            } catch (NumberFormatException e) {
                // Manejo de error en caso de que 'usuStr' no se pueda convertir a número
                miSesion.setAttribute("errorMessage", "El ID de usuario debe ser un número válido.");
            }
        } else {
            request.getSession().removeAttribute("usua");
        }

        // Obtenemos los puestos y permisos
        List<PuestoEmpleado> listaPuestos = controladora.listarPuestos();
        List<Permiso> listaPermisos = controladora.listarPermisos();

        miSesion.setAttribute("puestos", listaPuestos);
        miSesion.setAttribute("permisos", listaPermisos);

        // Redirigimos a la página de creación del usuario
        response.sendRedirect("altaUsuario.jsp");
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
   @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    boolean editar = false;
    int idEmpleado=10000000;
    try {
        // Obtener los parámetros del formulario
        String idEmpleadoStr = request.getParameter("idEmpleado");

        // Verificar si idEmpleadoStr tiene un valor (es decir, si ya existe un usuario que se va a editar)
        if (idEmpleadoStr != null && !idEmpleadoStr.isEmpty()) {
            idEmpleado = Integer.parseInt(idEmpleadoStr); // Parsear el idEmpleado
            editar = true; // Indicar que estamos en modo edición
        }

        int noEmpleado = Integer.parseInt(request.getParameter("noEmpleado"));
        int puestoId = Integer.parseInt(request.getParameter("puesto"));
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String contrasena = request.getParameter("contrasenia");
        String fechaIngresoStr = request.getParameter("fechaI");

        // Convertir la fecha de ingreso (String a Date)
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date fechaIngreso = dateFormat.parse(fechaIngresoStr);

        // Obtener los permisos seleccionados (evitando NullPointerException)
        String[] permisos = request.getParameterValues("permisos");
        if (permisos == null) {
            permisos = new String[]{"1"}; // Si es null, asignamos el valor por defecto
        }
        List<Permiso> lp = controladora.obtenerListaPermisos(permisos);

        // Obtener el puesto
        PuestoEmpleado p = controladora.obtenerPuesto(puestoId);

        // Crear o Editar el usuario
        if (editar) {
            // Editar usuario existente (utilizando el idEmpleado)
            // Lógica para editar el usuario con el idEmpleado
            controladora.editarUsuario(idEmpleado, noEmpleado, nombre, apellido, contrasena, fechaIngreso, p, lp);
            response.sendRedirect("UsuariosSV");  // Redirigir a la lista de usuarios
        } else {
            // Crear un nuevo usuario
            controladora.crearUsuario(noEmpleado, nombre, apellido, contrasena, fechaIngreso, p, lp);
            response.sendRedirect("UsuariosSV");  // Redirigir a la lista de usuarios
        }

    } catch (NumberFormatException e) {
        request.getSession().setAttribute("errorMessage", "El número de empleado debe ser un valor numérico.");
        response.sendRedirect("altaUsuario.jsp");
    } catch (IOException | ParseException e) {
        request.getSession().setAttribute("errorMessage", "No se pudo registrar el usuario.");
        response.sendRedirect("altaUsuario.jsp");
    }
}


    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
