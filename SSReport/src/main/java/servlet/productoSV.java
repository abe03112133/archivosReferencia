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
import logica.Produccion.Producto;

@WebServlet(name = "productoSV", urlPatterns = {"/productoSV"})
public class productoSV extends HttpServlet {

    ControladoraLogicaJPA controladora = new ControladoraLogicaJPA();

    private boolean verificarCamposObligatorios(HttpServletRequest request, String... nombresCampos) {
        for (String campo : nombresCampos) {
            String valor = request.getParameter(campo);
            if (valor == null || valor.trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private Integer getInt(HttpServletRequest request, String param) {
        String val = request.getParameter(param);
        return (val != null && !val.isEmpty()) ? Integer.parseInt(val) : null;
    }

    private Double getDouble(HttpServletRequest request, String param) {
        String val = request.getParameter(param);
        return (val != null && !val.isEmpty()) ? Double.parseDouble(val) : null;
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

        // Obtener el parámetro 'codigo' de la URL
        String codigoProducto = request.getParameter("c");

        if (codigoProducto != null && !codigoProducto.isEmpty()) {
            try {
                // Intentar convertir el código del producto a un número
                int codigo = Integer.parseInt(codigoProducto);
                // Obtener el producto por código
                Producto producto = controladora.obtenerProductoPorCodigo(codigo);

                if (producto != null) {
                    // Si el producto existe, pasarlo al JSP para editarlo
                    request.setAttribute("producto", producto);
                    request.setAttribute("editar", codigo);
                    request.getRequestDispatcher("producto.jsp").forward(request, response);
                } else {
                    // Si no se encuentra el producto, redirigir con un mensaje de error
                    request.getSession().setAttribute("errorMessage", "Producto no encontrado.");
                    request.removeAttribute("editar");
                    response.sendRedirect("listaProductos.jsp");
                }
            } catch (NumberFormatException e) {
                // Si hay un error al convertir el código, redirigir con un mensaje de error
                request.getSession().setAttribute("errorMessage", "Código de producto inválido.");
                response.sendRedirect("listaProductos.jsp");
            }
        } else {
            // Si no existe 'codigo', redirigir a la lista de productos
            List<Producto> listProducto = controladora.listarProductos();
            request.setAttribute("listProducto", listProducto);
            request.getRequestDispatcher("listaProductos.jsp").forward(request, response);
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

        try {
            // Verificar campos obligatorios
            boolean camposValidos = verificarCamposObligatorios(request,
                    "codigo", "nombre", "codNombre"
            );

            if (!camposValidos) {
                request.setAttribute("errorMessage", "Todos los campos obligatorios deben ser completados.");
                request.getRequestDispatcher("/paginaError.jsp").forward(request, response); // Redirigir a una página de error
                return;
            }

            // Obtener y convertir los valores
            int codigo = getInt(request, "codigo");
            String nombre = request.getParameter("nombre");
            String codNombre = request.getParameter("codNombre");

            Double tMasaMin = getDouble(request, "tMasaMin");
            Double tMasaMax = getDouble(request, "tMasaMax");

            Double fAlturaMin = getDouble(request, "fAlturaMin");
            Double fAlturaMax = getDouble(request, "fAlturaMax");
            Double fLargoMin = getDouble(request, "fLargoMin");
            Double fLargoMax = getDouble(request, "fLargoMax");
            Double fAnchoMin = getDouble(request, "fAnchoMin");
            Double fAnchoMax = getDouble(request, "fAnchoMax");
            Double fPesoMin = getDouble(request, "fPesoMin");
            Double fPesoMax = getDouble(request, "fPesoMax");

            Double hAlturaMin = getDouble(request, "hAlturaMin");
            Double hAlturaMax = getDouble(request, "hAlturaMax");
            Double hLargoMin = getDouble(request, "hLargoMin");
            Double hLargoMax = getDouble(request, "hLargoMax");
            Double hAnchoMin = getDouble(request, "hAnchoMin");
            Double hAnchoMax = getDouble(request, "hAnchoMax");
            Double hPesoMin = getDouble(request, "hPesoMin");
            Double hPesoMax = getDouble(request, "hPesoMax");

            Double tAlturaMin = getDouble(request, "tAlturaMin");
            Double tAlturaMax = getDouble(request, "tAlturaMax");
            Double tLargoMin = getDouble(request, "tLargoMin");
            Double tLargoMax = getDouble(request, "tLargoMax");
            Double tAnchoMin = getDouble(request, "tAnchoMin");
            Double tAnchoMax = getDouble(request, "tAnchoMax");
            Double tPesoMin = getDouble(request, "tPesoMin");
            Double tPesoMax = getDouble(request, "tPesoMax");

            // Crear o actualizar el producto
            Producto p = new Producto(
                    codigo, codNombre, nombre,
                    tMasaMin, tMasaMax,
                    fAlturaMin, fAlturaMax, fLargoMin, fLargoMax, fAnchoMin, fAnchoMax, fPesoMin, fPesoMax,
                    hAlturaMin, hAlturaMax, hLargoMin, hLargoMax, hAnchoMin, hAnchoMax, hPesoMin, hPesoMax,
                    tAlturaMin, tAlturaMax, tLargoMin, tLargoMax, tAnchoMin, tAnchoMax, tPesoMin, tPesoMax
            );

            controladora.CrearEditarProducto(p);

            HttpSession miSesion = request.getSession();
            miSesion.setAttribute("successMessage", "Datos guardados con exito.");
            response.sendRedirect("productoSV");

        } catch (NumberFormatException e) {
            // En caso de error al convertir los valores numéricos
            request.setAttribute("errorMessage", "Error al procesar los valores numéricos. Asegúrese de que todos los valores sean correctos.");
            request.getRequestDispatcher("/paginaError.jsp").forward(request, response);
        } catch (Exception e) {
            // Captura cualquier otro tipo de excepción
            request.setAttribute("errorMessage", "Ocurrió un error inesperado. Por favor, intente nuevamente.");
            request.getRequestDispatcher("/paginaError.jsp").forward(request, response);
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
