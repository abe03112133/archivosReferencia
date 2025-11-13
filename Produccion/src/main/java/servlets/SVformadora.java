package servlets;

import com.firework.gson.*;
import java.io.BufferedReader;
import persistencia.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.persistence.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import logica.*;

@WebServlet(name = "SVformadora", urlPatterns = {"/SVformadora"})
public class SVformadora extends HttpServlet {

    private FormadoraJpaController formadoraCtrl;

    @Override
    public void init() throws ServletException {
        super.init();
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("produccionPU");
        formadoraCtrl = new FormadoraJpaController(emf);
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

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        Gson gson = new Gson();

        try {
            List<Formadora> hornos = formadoraCtrl.findFormadoraEntities(); // Obtener todos los datos
            String json = gson.toJson(hornos);
            response.getWriter().write(json);
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Error al obtener los datos.\"}");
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

        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            // Leer JSON del request
            StringBuilder sb = new StringBuilder();
            BufferedReader reader = request.getReader();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }

            // Convertir JSON a array de objetos
            Gson gson = new Gson();
            Registro[] registros = gson.fromJson(sb.toString(), Registro[].class);

            // Guardar cada línea en la tabla Formadora
            for (Registro reg : registros) {
                Formadora formadora = new Formadora(
                        reg.getUsuario(),
                        reg.getProducto(),
                        reg.getFechaHora(),
                        reg.getLinea(),
                        reg.getLargo(),
                        reg.getAncho(),
                        reg.getAlto(),
                        reg.getPeso()
                );
                formadoraCtrl.create(formadora);
            }

            out.print("Registros de formadora guardados\"}");
        } catch (Exception e) {
            e.printStackTrace();
            out.print("error: " + e.getMessage() + "\"}");
        } finally {
            out.flush();
            out.close();
        }
    }

    // Clase auxiliar para mapear JSON
    private static class Registro {

        private String usuario;
        private String producto;
        private String fechaHora;
        private int linea;
        private int largo;
        private int ancho;
        private int alto;
        private int peso;

        public String getUsuario() {
            return usuario;
        }

        public String getProducto() {
            return producto;
        }

        public String getFechaHora() {
            return fechaHora;
        }

        public int getLinea() {
            return linea;
        }

        public int getLargo() {
            return largo;
        }

        public int getAncho() {
            return ancho;
        }

        public int getAlto() {
            return alto;
        }

        public int getPeso() {
            return peso;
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
