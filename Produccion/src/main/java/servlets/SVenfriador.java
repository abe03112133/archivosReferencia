package servlets;

import com.firework.gson.*;
import java.io.BufferedReader;
import persistencia.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.persistence.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import logica.*;

/**
 *
 * @author g_mdz
 */
@WebServlet(name = "SVenfriador", urlPatterns = {"/SVenfriador"})
public class SVenfriador extends HttpServlet {

    private EnfriadorJpaController enfriadorCtrl;

    @Override
    public void init() throws ServletException {
        super.init();
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("produccionPU");
        enfriadorCtrl = new EnfriadorJpaController(emf);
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
            List<Enfriador> datos = enfriadorCtrl.findEnfriadorEntities(); // Obtener todos los datos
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

        // Leer JSON desde el body
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = request.getReader()) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }

        Gson gson = new Gson();
        JsonObject json = gson.fromJson(sb.toString(), JsonObject.class);

        String usuario = json.get("usuario").getAsString();
        String producto = json.get("producto").getAsString();
        String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        JsonArray datos = json.getAsJsonArray("datos"); // array de 8 líneas

        try {
            for (int i = 0; i < datos.size(); i++) {
                JsonObject linea = datos.get(i).getAsJsonObject();

                int lineaNum = i + 1;
                int largo = linea.get("largo").getAsInt();
                int ancho = linea.get("ancho").getAsInt();
                int alto = linea.get("alto").getAsInt();
                int peso = linea.get("peso").getAsInt();
                int tempSalida = linea.get("tempSalida").getAsInt();

                Enfriador c = new Enfriador();
                c.setUsuario(usuario);
                c.setProducto(producto);
                c.setFechaHora(fechaHora);
                c.setLinea(lineaNum);
                c.setLargo(largo);
                c.setAncho(ancho);
                c.setAlto(alto);
                c.setPeso(peso);
                c.setTempSalida(tempSalida);

                // Guardar en BD
                enfriadorCtrl.create(c);
            }

            response.setContentType("text/plain");
            response.getWriter().println("Datos del enfriador guardados correctamente.");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error al guardar los datos: " + e.getMessage());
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
