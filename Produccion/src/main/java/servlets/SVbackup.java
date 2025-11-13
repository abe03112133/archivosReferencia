package servlets;

import java.io.IOException;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author g_mdz
 */
@WebServlet(name = "SVbackup", urlPatterns = {"/SVbackup"})
public class SVbackup extends HttpServlet {

    private static final String DB_USER = "root";          // tu usuario MySQL
    private static final String DB_PASS = "";              // tu contraseña
    private static final String DB_NAME = "produccion";   // tu base de datos
    private static final String MYSQL_PATH = "C:/xampp/mysql/bin/mysqldump.exe"; // ruta a mysqldump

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
        String codigoIngresado = request.getParameter("codigo");
        String codigoSecreto = "produccion"; // cambia por lo que quieras

        // Verificar el código
        if (codigoIngresado == null || !codigoIngresado.equals(codigoSecreto)) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().write(
                    "<script>alert('Acceso denegado: código inválido.');"
                    + "window.history.back();</script>"
            );
            return;
        }

        // Verificar la IP de origen
        String clientIp = request.getRemoteAddr();
        String ipAutorizada = "128.23.35.70"; // La IP fija de la PC permitida

        if (!clientIp.equals(ipAutorizada)) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().write(
                    "<script>alert('Acceso denegado: su equipo no está autorizado.');"
                    + "window.history.back();</script>"
            );
            return;
        }

        // Nombre dinámico del archivo
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = "backup_" + DB_NAME + "_" + timeStamp + ".sql";

        // Comando para ejecutar mysqldump
        String command = String.format("%s -u%s %s", MYSQL_PATH, DB_USER, DB_NAME);

        Process process = Runtime.getRuntime().exec(command);

        // Preparar respuesta HTTP como descarga
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        // Leer la salida del proceso y mandarla al cliente
        try (InputStream in = process.getInputStream(); OutputStream out = response.getOutputStream()) {

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        }

        try {
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                throw new RuntimeException("Error al generar respaldo. Código: " + exitCode);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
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
