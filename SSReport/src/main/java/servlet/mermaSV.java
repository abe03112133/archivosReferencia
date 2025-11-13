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
import logica.Produccion.Merma;
import logica.Produccion.Produccion;

@WebServlet(name = "mermaSV", urlPatterns = {"/mermaSV"})
public class mermaSV extends HttpServlet {

    ControladoraLogicaJPA controladora = new ControladoraLogicaJPA();

    // Método para manejar valores nulos o vacíos y convertir a double
    private double parseOrDefault(String value) {
        return (value == null || value.trim().isEmpty()) ? 0.0 : Double.parseDouble(value);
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

        String op = request.getParameter("op");
        List<Merma> listMerma = controladora.listarMerma();
        List<Produccion> listaProducciones = controladora.listaProdActivas();

        if (op != null) {
            switch (op) {
                case "listar":
                    HttpSession miSesion = request.getSession();
                    miSesion.setAttribute("listMerma", listMerma);
                    response.sendRedirect("listaMerma.jsp");
                    return;
                case "nuevo":
                    HttpSession misession = request.getSession();
                    misession.setAttribute("listaProducciones", listaProducciones);
                    response.sendRedirect("merma.jsp");
                    return;

            }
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

        // Obtener los parámetros del formulario
        String produccionStr = request.getParameter("Produccion");
        String usuarioStr = request.getParameter("Empleado");

        try {
            int produccion = parseOrError(produccionStr, "Producción");
            int usuario = parseOrError(usuarioStr, "Empleado");
            double deforme = parseOrDefault(request.getParameter("deforme"));
            double pegadaOdoble = parseOrDefault(request.getParameter("pegadaOdoble"));
            double sinCorte = parseOrDefault(request.getParameter("sinCorte"));
            double arrugadoDescongelado = parseOrDefault(request.getParameter("arrugadoDescongelado"));
            double abierto = parseOrDefault(request.getParameter("abierto"));
            double mediciones = parseOrDefault(request.getParameter("mediciones"));
            double dorado = parseOrDefault(request.getParameter("dorado"));
            double piso = parseOrDefault(request.getParameter("piso"));
            double masa = parseOrDefault(request.getParameter("masa"));
            double charolas = parseOrDefault(request.getParameter("charolas"));
            double produccionError = parseOrDefault(request.getParameter("produccion"));
            double otro = parseOrDefault(request.getParameter("otro"));
            String observacion = request.getParameter("observacion");

            controladora.nuevaMerma(produccion, usuario, deforme, pegadaOdoble, sinCorte,
                    arrugadoDescongelado, abierto, mediciones, dorado, piso, masa,
                    charolas, produccionError, otro, observacion);

            response.sendRedirect("mermaSV?op=listar");

        } catch (Exception e) {
            // Manejar la excepción y redirigir con un mensaje de error
            HttpSession session = request.getSession();
            session.setAttribute("errorMessage", "Error al procesar los datos: " + e.getMessage());
            response.sendRedirect("mermaSV?op=nuevo");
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
