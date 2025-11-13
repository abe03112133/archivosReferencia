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

@WebServlet(name = "SVdivisora", urlPatterns = {"/SVdivisora"})
public class SVdivisora extends HttpServlet {

    private DivisoraJpaController divisoraCtrl;
    private EdificioJpaController edificioCtrl;

    @Override
    public void init() throws ServletException {
        super.init();
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("produccionPU");
        divisoraCtrl = new DivisoraJpaController(emf);
        edificioCtrl = new EdificioJpaController(emf);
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
            List<Divisora> datos = divisoraCtrl.findDivisoraEntities(); // Obtener todos los datos
            String json = gson.toJson(datos);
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
            // Leer JSON completo
            StringBuilder sb = new StringBuilder();
            BufferedReader reader = request.getReader();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }

            // Convertir a array de objetos
            Gson gson = new Gson();
            Registro[] registros = gson.fromJson(sb.toString(), Registro[].class);

            Registro edi = registros[1];
            Edificio edificio = new Edificio(
                    edi.getUsuario(),
                    edi.getFechaHora(),
                    edi.gettempE(),
                    edi.gethumE(),
                    edi.gettempR(),
                    edi.gethumR()
            );
            edificioCtrl.create(edificio);

            // Guardar cada línea
            for (Registro reg : registros) {
                Divisora div = new Divisora(
                        reg.getUsuario(),
                        reg.getProducto(),
                        reg.getFechaHora(),
                        reg.getLinea(),
                        reg.getPeso()
                );
                divisoraCtrl.create(div);
            }

            out.print("{\"status\":\"ok\", \"mensaje\":\"Todos los registros guardados\"}");
        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"status\":\"error\", \"mensaje\":\"" + e.getMessage() + "\"}");
        } finally {
            out.flush();
            out.close();
        }
    }

    // Clase interna para mapear cada registro
    private static class Registro {

        private String usuario;
        private String producto;
        private String fechaHora;
        private int linea;
        private int peso;

        private int edificioTemp;
        private int edificioHum;
        private int reposadorTemp;
        private int reposadorHum;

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

        public int getPeso() {
            return peso;
        }

        public int gettempE() {
            return edificioTemp;
        }

        public int gethumE() {
            return edificioHum;
        }

        public int gettempR() {
            return reposadorTemp;
        }

        public int gethumR() {
            return reposadorHum;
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
