
package servlet;

import controladora.ControladoraLogicaJPA;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.Produccion.Lote;

/**
 *
 * @author g_mdz
 */
@WebServlet(name = "nuevoPolveoSV", urlPatterns = {"/nuevoPolveoSV"})
public class nuevoPolveoSV extends HttpServlet {

    ControladoraLogicaJPA controladora = new ControladoraLogicaJPA();

    public String obtenerHoraActual() {
        // Obtener la hora actual
        LocalTime horaActual = LocalTime.now();

        // Formatear la hora en el formato HH:mm:ss
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        return horaActual.format(formatter);
    }

    private int parseOrError(String value, String fieldName) throws Exception {
        if (value == null || value.trim().isEmpty()) {
            throw new Exception("Error '" + fieldName + "'.");
        }
        return Integer.parseInt(value);
    }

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
        
        String polveoStr = request.getParameter("idProduccion");
        int produccion=0;
                
        try{
            
            produccion = Integer.parseInt(polveoStr);
            List <Lote> lotes = controladora.listarLotes(produccion);

            HttpSession misession = request.getSession();
            misession.setAttribute("listaLotes", lotes);

            response.sendRedirect("listaLotes.jsp");
        }
        catch(Exception e){
            request.getSession().setAttribute("errorMessage", "Hubo un error al cargar.");
            response.sendRedirect("produccion.jsp");
        }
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

        // Obtener datos del formulario
        String polveoStr = request.getParameter("harina");
        String siloStr = request.getParameter("silo");
        String produccionStr = request.getParameter("produccion");
        String usuarioStr = request.getParameter("usuario");
        try {
            int produccion = parseOrError(produccionStr, "Producción");
            int usuario = parseOrError(usuarioStr, "Empleado");
            int silo = parseOrError(siloStr, "Silo "+siloStr);
            double harina = Double.parseDouble(polveoStr);
            String horaActual = obtenerHoraActual();

            controladora.nuevaHpolveo(harina,silo, horaActual, produccion, usuario);
            // Responder al cliente (fetch en JavaScript)
            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            out.print("Datos recibidos correctamente");
            out.flush();

        } catch (NumberFormatException e) {
            // Si ocurre un error al parsear los números
            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            out.print("Error de formato: Verifique que los campos numéricos sean correctos.");
            out.flush();

        } catch (Exception e) {
            // Capturar cualquier otro tipo de excepción
            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            out.print("Ocurrió un error: " + e.getMessage());
            out.flush();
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
