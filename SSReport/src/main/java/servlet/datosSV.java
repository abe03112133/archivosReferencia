package servlet;

import controladora.ControladoraLogicaJPA;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.Produccion.DatoLinea;
import logica.Produccion.Produccion;

@WebServlet(name = "datosSV", urlPatterns = {"/datosSV"})
public class datosSV extends HttpServlet {

    ControladoraLogicaJPA controladora = new ControladoraLogicaJPA();

    public String obtenerHoraActual() {
        // Obtener la hora actual
        LocalTime horaActual = LocalTime.now();

        // Formatear la hora en el formato HH:mm:ss
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        return horaActual.format(formatter);
    }

    private double parseDoubleOrZero(String value) {
        try {
            return (value != null && !value.isEmpty()) ? Double.parseDouble(value) : 0;
        } catch (NumberFormatException e) {
            return 0; // Retorna 0 si hay error en la conversión
        }
    }

    private int parseIntOrZero(String value) {
        try {
            return (value != null && !value.isEmpty()) ? Integer.parseInt(value) : 0;
        } catch (NumberFormatException e) {
            return 0; // Retorna 0 si hay error en la conversión
        }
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

        // Obtener el equipo seleccionado (puede ser "Horno", "Enfriador", "3", etc.)
        String equipoSeleccionado = request.getParameter("equipo");

        // Obtener las listas desde la base de datos
        List<DatoLinea> listaLineas = controladora.traerDatosLinea();
        List<Produccion> listaProducciones = controladora.listaProdActivas();

        List<DatoLinea> listaFiltrada = new ArrayList<>();
        int idEquipo = 0;

        if (equipoSeleccionado != null) {
            try {
                // Si es un número, lo convierte directamente
                idEquipo = Integer.parseInt(equipoSeleccionado);
            } catch (NumberFormatException e) {
                // Si no es número, intenta con los nombres
                switch (equipoSeleccionado) {
                    case "Divisora":
                        idEquipo = 1;
                        break;
                    case "Formadora":
                        idEquipo = 2;
                        break;
                    case "Horno":
                        idEquipo = 3;
                        break;
                    case "Enfriador":
                        idEquipo = 4;
                        break;
                    case "Congelador":
                        idEquipo = 5;
                        break;
                    case "Calidad":
                        idEquipo = 6;
                        break;
                    case "Nuevo":
                        HttpSession misession = request.getSession();
                        misession.setAttribute("listaProducciones", listaProducciones);
                        response.sendRedirect("nuevosDatos.jsp");
                        return;
                }
            }

            // Filtrar la lista por el idEquipo
            for (DatoLinea dato : listaLineas) {
                if (dato.getEquipo().getIdEquipo() == idEquipo) {
                    listaFiltrada.add(dato);
                }
            }
        }

        // Guardar la lista filtrada en sesión
        HttpSession miSesion = request.getSession();
        miSesion.setAttribute("listaD", listaFiltrada);

        // Redirigir al JSP con el id del equipo como parámetro
        response.sendRedirect("listaDatosLinea.jsp?idEquipo=" + idEquipo);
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

        String equipoStr = request.getParameter("idEquipo");
        String UsuarioStr = request.getParameter("Usuario");
        String ProduccionStr = request.getParameter("Produccion");
        try {
            HttpSession session = request.getSession(); // Inicializar sesión una vez
            Map<String, String> formularioDatos = new HashMap<>(); // Mapa para guardar los datos

            if (equipoStr == null || equipoStr.trim().isEmpty()) {
                session.setAttribute("errorMessage", "Error seleccion Equipo");
                return; // El parámetro "idEquipo" está vacío
            }
            if (UsuarioStr == null || UsuarioStr.trim().isEmpty()) {
                session.setAttribute("errorMessage", "Ususario no valido");
                return; // El parámetro "Usuario" está vacío
            }
            if (ProduccionStr == null || ProduccionStr.trim().isEmpty()) {
                session.setAttribute("errorMessage", "Seleccione una produccion...");
                return; // El parámetro "Produccion" está vacío
            }
            // Guardar todos los datos primero
            for (int i = 1; i <= 8; i++) {
                // Obtén los valores como String
                String largoStr = request.getParameter("largo" + i);
                String anchoStr = request.getParameter("ancho" + i);
                String altoStr = request.getParameter("alto" + i);
                String pesoStr = request.getParameter("peso" + i);
                String tempSalidaStr = request.getParameter("temp" + i);
                String lineaStr = request.getParameter("linea" + i);

                // Almacenar los datos de la línea en el mapa
                formularioDatos.put("largo" + i, largoStr);
                formularioDatos.put("ancho" + i, anchoStr);
                formularioDatos.put("alto" + i, altoStr);
                formularioDatos.put("peso" + i, pesoStr);
                formularioDatos.put("temp" + i, tempSalidaStr);
                formularioDatos.put("linea" + i, lineaStr);
            }

            // Ahora, realiza la validación
            for (int i = 1; i <= 8; i++) {
                // Obtén los valores de los datos ya guardados
                String largoStr = formularioDatos.get("largo" + i);
                String anchoStr = formularioDatos.get("ancho" + i);
                String altoStr = formularioDatos.get("alto" + i);
                String pesoStr = formularioDatos.get("peso" + i);
                String tempSalidaStr = formularioDatos.get("temp" + i);
                String lineaStr = formularioDatos.get("linea" + i);
                String horaActual = obtenerHoraActual();

                // Convertir valores a los tipos adecuados
                double largo = parseDoubleOrZero(largoStr);
                double ancho = parseDoubleOrZero(anchoStr);
                double alto = parseDoubleOrZero(altoStr);
                double peso = parseDoubleOrZero(pesoStr);
                double tempSalida = parseDoubleOrZero(tempSalidaStr);
                int linea = parseIntOrZero(lineaStr);
                int equipo = parseIntOrZero(equipoStr);
                int usuario = parseIntOrZero(UsuarioStr);
                int produccion = parseIntOrZero(ProduccionStr);

                // Log para depuración
                // System.out.println(" Ususario " + usuario + " produccion " + produccion + " prueba " + horaActual + " Datos " + equipo + "," + largo + "," + ancho + "," + alto + "," + peso + "," + tempSalida + "," + linea);
                // Validar si los valores son correctos
                if (largo <= 0 || ancho <= 0 || alto <= 0 || peso <= 0 || tempSalida <= 0 || linea == 0 || equipo == 0) {
                    session.setAttribute("formularioDatos", formularioDatos);
                    session.setAttribute("errorMessage", "Datos inválidos en la línea " + i);
                    response.sendRedirect("nuevosDatos.jsp");
                    return; // Terminar la ejecución si hay un error
                }

                // Aquí puedes llamar a tu método para guardar los datos en la base de datos u otra acción
                controladora.nuevoDatoL(largo, ancho, alto, peso, tempSalida, horaActual, equipo, produccion, usuario, linea);
            }

            // Si todo es correcto, redirige a la lista de datos
            response.sendRedirect("datosSV?equipo=" + equipoStr);

        } catch (Exception e) {
            // Manejar la excepción y redirigir con un mensaje de error
            HttpSession session = request.getSession();
            session.setAttribute("errorMessage", "Error al procesar los datos: " + e.getMessage());
            response.sendRedirect("datosSV?equipo=" + equipoStr);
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
