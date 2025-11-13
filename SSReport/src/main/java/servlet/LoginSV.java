
package servlet;

import controladora.ControladoraLogicaJPA;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.Usuarios.Permiso;

@WebServlet(name = "LoginSV", urlPatterns = {"/LoginSV"})
public class LoginSV extends HttpServlet {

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
        // Cerrar sesión si se accede con GET
        HttpSession session = request.getSession(false); // No crear sesión si no existe
        if (session != null) {
            session.invalidate(); // Invalida la sesión
        }
        response.sendRedirect("login.jsp"); // Redirige al login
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

        String user = request.getParameter("usuario");
        String contra = request.getParameter("contrasena");
        int noEmpleado; // Declarar fuera del try

        try {
            noEmpleado = Integer.parseInt(user); // Intentar convertir el usuario a número
        } catch (NumberFormatException e) {
            // Si falla la conversión, redirigir con mensaje de error y detener la ejecución
            HttpSession session = request.getSession();
            session.setAttribute("errorMessage", "Usuario o contraseña incorrectos.");
            response.sendRedirect("login.jsp");
            return; // Detiene la ejecución para evitar que siga el flujo del código
        }

        boolean validacion = controladora.validarUsuario(noEmpleado, contra);

        if (validacion) {
            String nombreC = controladora.nombreUsuario(noEmpleado);
            List<Permiso> listPermisos = controladora.listarPermisosUsu(noEmpleado);
            HttpSession misession = request.getSession(true);
            misession.setAttribute("usuario", user); // Guardar como número en la sesión
            misession.setAttribute("nombreC", nombreC);
            misession.setAttribute("listaPermisos", listPermisos);
            response.sendRedirect("dashboard.jsp");
        } else {
            HttpSession session = request.getSession();
            session.setAttribute("errorMessage", "Usuario o contraseña incorrectos.");
            response.sendRedirect("login.jsp");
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
