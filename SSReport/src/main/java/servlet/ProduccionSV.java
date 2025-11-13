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
import logica.Produccion.*;

@WebServlet(name = "ProduccionSV", urlPatterns = {"/ProduccionSV"})
public class ProduccionSV extends HttpServlet {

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

        List<Producto> listProducto = controladora.listarProductos();
        List<Produccion> listProduccion = controladora.listarProduccion();

        HttpSession miSesion = request.getSession();
        miSesion.setAttribute("listProduccion", listProduccion);
        miSesion.setAttribute("listProducto", listProducto);
        response.sendRedirect("produccion.jsp");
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
        try {
            String accion = request.getParameter("accion");

            if ("terminar".equals(accion)) {
                // Obtener el ID de producción
                int idProduccion = Integer.parseInt(request.getParameter("idProduccion"));

                if (controladora.terminarProduccion(idProduccion)) {
                    request.getSession().setAttribute("successMessage", "Producción terminada correctamente.");
                } else {
                    request.getSession().setAttribute("errorMessage", "Error al terminar la producción.");
                }
                // Actualizar la lista en la sesión
                List<Produccion> listaProduccion = controladora.listarProduccion();
                request.getSession().setAttribute("listProduccion", listaProduccion);
                response.sendRedirect("produccion.jsp");
                return;
            }
            if ("comentario".equals(accion)) {

                response.sendRedirect("dashboardSV?accion=inicio");
                return;
            }

            // Si es una nueva producción
            int codProducto = Integer.parseInt(request.getParameter("codProducto"));
            String fechaProduccionStr = request.getParameter("fechaProduccion");

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date fechaProduccion = dateFormat.parse(fechaProduccionStr);

            controladora.crearProduccion(fechaProduccion, codProducto);

            List<Produccion> listaProduccion = controladora.listarProduccion();
            request.getSession().setAttribute("listProduccion", listaProduccion);
            response.sendRedirect("produccion.jsp");

        } catch (NumberFormatException e) {
            request.getSession().setAttribute("errorMessage", "Error en el código de producto.");
            response.sendRedirect("produccion.jsp");
        } catch (ParseException e) {
            request.getSession().setAttribute("errorMessage", "Error en el formato de la fecha.");
            response.sendRedirect("produccion.jsp");
        } catch (Exception e) {
            request.getSession().setAttribute("errorMessage", "Hubo un error al registrar la producción.");
            response.sendRedirect("produccion.jsp");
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
