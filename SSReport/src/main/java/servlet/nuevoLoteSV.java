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
import logica.Produccion.Produccion;

@WebServlet(name = "nuevoLoteSV", urlPatterns = {"/nuevoLoteSV"})
public class nuevoLoteSV extends HttpServlet {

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

        List<Produccion> listaProdA = controladora.listaProdActivas();

        HttpSession misession = request.getSession();
        misession.setAttribute("listaProdActiva", listaProdA);

        response.sendRedirect("preparacion.jsp");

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

        String tempHarina = request.getParameter("tempHarina");
        String tempAgua = request.getParameter("tempAgua");
        String cantidadAgua = request.getParameter("cantidadAgua");
        String tempMasa = request.getParameter("tempMasa");
        
        String horaInicio = request.getParameter("horaInicio");
        String horaFinal = request.getParameter("horaFinal");
        
        String harina = request.getParameter("harina");
        String azucar = request.getParameter("azucar");
        String siloStr = request.getParameter("silo");
        String batchIdStr = request.getParameter("batchId");
        String horaDescarga = request.getParameter("hora");
        String batidoraStr = request.getParameter("batidora");
        
        String usuarioStr = request.getParameter("usuario");
        String produccionStr = request.getParameter("produccion");

        try {

            int produccion = parseOrError(produccionStr, "Producción");
            int usuario = parseOrError(usuarioStr, "Empleado");

            int batchId = parseOrError(batchIdStr, "Batch");
            int batidora = parseOrError(batidoraStr, "batidora");
            int silo = parseOrError(siloStr, "silo");
            
            double tempHarinaVal = Double.parseDouble(tempHarina);
            double tempAguaVal = Double.parseDouble(tempAgua);
            double cantidadAguaVal = Double.parseDouble(cantidadAgua);
            double tempMasaVal = Double.parseDouble(tempMasa);
            double harinaVal = Double.parseDouble(harina);
            double azucarVal = Double.parseDouble(azucar);
            
            controladora.nuevoLote(batchId,silo,batidora,horaDescarga,horaInicio,horaFinal,
                    harinaVal,azucarVal,tempAguaVal,tempHarinaVal,cantidadAguaVal,tempMasaVal,
                    produccion,usuario);
            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            out.print("Datos recibidos correctamente");
            out.flush();
            

        } catch (NumberFormatException e) {
            // Si ocurre un error al parsear los números
            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            out.print("Error de formato: Verifique que los campos sean correctos.");
            out.flush();

        } catch (Exception e) {
            // Capturar cualquier otro tipo de excepción
            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            out.print("Ocurrió un error: " + e.getMessage());
            out.flush();

        }

        // Responder al cliente (fetch en JavaScript)
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.print("Datos recibidos correctamente");
        out.flush();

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
