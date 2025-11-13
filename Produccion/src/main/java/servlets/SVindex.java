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

@WebServlet(name = "SVindex", urlPatterns = {"/SVindex"})
public class SVindex extends HttpServlet {

    private HornoJpaController hornoCtrl;
    private CongeladorJpaController congeladorCtrl;
    private EnfriadorJpaController enfriadorCtrl;
    private FormadoraJpaController formadoraCtrl;
    private DivisoraJpaController divisoraCtrl;
    private EdificioJpaController edificioCtrl;

    @Override
    public void init() throws ServletException {
        super.init();
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("produccionPU");
        hornoCtrl = new HornoJpaController(emf);
        congeladorCtrl = new CongeladorJpaController(emf);
        enfriadorCtrl = new EnfriadorJpaController(emf);
        formadoraCtrl = new FormadoraJpaController(emf);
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

        // Obtener últimos registros
        List<Horno> ultimosHornos = hornoCtrl.findUltimosHornos();
        List<Congelador> ultimosCongeladores = congeladorCtrl.findUltimosCongeladores();
        List<Enfriador> ultimosEnfriadores = enfriadorCtrl.findUltimosEnfriadores();
        List<Divisora> ultimasDivisoras = divisoraCtrl.findUltimasDivisoras();
        List<Formadora> ultimasFormadoras = formadoraCtrl.findUltimasFormadoras();

        // Armar objeto de respuesta
        UltimosRegistros respuesta = new UltimosRegistros();
        respuesta.horno = ultimosHornos;
        respuesta.congelador = ultimosCongeladores;
        respuesta.enfriador = ultimosEnfriadores;
        respuesta.divisora = ultimasDivisoras;
        respuesta.formadora = ultimasFormadoras;

        // Convertir a JSON
        Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").create();
        String json = gson.toJson(respuesta);

        // Configurar y enviar respuesta
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
    }

    class UltimosRegistros {

        public List<Horno> horno;
        public List<Congelador> congelador;
        public List<Enfriador> enfriador;
        public List<Divisora> divisora;
        public List<Formadora> formadora;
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
        processRequest(request, response);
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
