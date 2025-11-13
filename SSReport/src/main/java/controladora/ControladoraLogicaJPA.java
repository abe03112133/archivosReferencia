package controladora;

import java.util.ArrayList;
import java.util.Date;
import persistencia.*;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import logica.Produccion.*;
import logica.Usuarios.*;

public class ControladoraLogicaJPA {

    UsuarioJpaController usuJpa = new UsuarioJpaController();
    PuestoEmpleadoJpaController puestoJpa = new PuestoEmpleadoJpaController();
    PermisoJpaController permisosJpa = new PermisoJpaController();
    ProduccionJpaController produccionJpa = new ProduccionJpaController();
    ProductoJpaController productoJpa = new ProductoJpaController();
    DatoLineaJpaController datoLineaJpa = new DatoLineaJpaController();
    LineaJpaController lineaJpa = new LineaJpaController();
    EquipoJpaController equipoJpa = new EquipoJpaController();
    MermaJpaController mermaJpa = new MermaJpaController();
    PolveoJpaController polveoJpa = new PolveoJpaController();
    LoteJpaController loteJpa = new LoteJpaController();
    ComentarioJpaController comentJpa = new ComentarioJpaController();

    public List<Produccion> listarProduccion() {
        return produccionJpa.findProduccionEntities();
    }

    public List<Produccion> listaProdActivas() {
        return produccionJpa.findProduccionByEstado(true);
    }

    public Produccion obtenerUltimaProduccion() {
        return produccionJpa.findUltimaProduccionActiva();
    }

    public Produccion obtenerProduccionPorId(int p) {

        return produccionJpa.findProduccion(p);
    }

    public void crearProduccion(Date fechaProduccion, int codProducto) {

        Producto p = productoJpa.findProducto(codProducto);

        if (p != null) {
            Produccion produccion = new Produccion(fechaProduccion, p);
            // Agregar la producción a la lista del producto
            p.getProd().add(produccion);
            // Guardar la producción en la base de datos
            produccionJpa.create(produccion);
        } else {
            System.out.println("Error con Producto.");
        }
    }

    public boolean terminarProduccion(int idProduccion) {
        try {
            Produccion p = produccionJpa.findProduccion(idProduccion);
            if (p != null) {
                p.setEstado(false); // Cambiar estado a "Terminada"
                produccionJpa.edit(p);
                return true; // Éxito
            }
        } catch (Exception ex) {
            Logger.getLogger(ControladoraLogicaJPA.class.getName()).log(Level.SEVERE, "Error al terminar producción", ex);
        }
        return false; // Fallo
    }

    public List<Producto> listarProductos() {
        return productoJpa.findProductoEntities();
    }

    public List<Usuario> listarUsuarios() {
        return usuJpa.findUsuarioEntities();
    }

    public void editarUsuario(int idEmpleado, int noEmpleado, String nombre, String apellido, String contrasena, Date fechaIngreso, PuestoEmpleado p, List<Permiso> lp) {
        // Buscar el usuario a editar por su idEmpleado
        Usuario u = buscarUsuario(idEmpleado);

        if (u != null) {
            // Si el usuario existe, actualizamos los atributos
            u.setNoEmpleado(noEmpleado);
            u.setNombre(nombre);
            u.setApellido(apellido);
            u.setContrasena(contrasena);
            u.setIngreso(fechaIngreso);
            u.setPuesto(p);  // Asumiendo que el puesto es una relación
            u.setPermisos(lp);  // Asumiendo que los permisos son una lista

            try {
                usuJpa.edit(u);  // Editar el usuario usando el método de persistencia

            } catch (Exception e) {
                // Manejo de excepciones si no se puede editar el usuario
                e.printStackTrace();
                // Aquí podrías mostrar un mensaje de error o realizar otra acción en caso de fallo
            }
        } else {
            // Si el usuario no se encuentra, puedes mostrar un mensaje de error
            System.out.println("Usuario con ID " + idEmpleado + " no encontrado.");
        }
    }

    public boolean validarUsuario(int noEmpleado, String contra) {
        Usuario usu = usuJpa.findUsuarioByNoEmpleado(noEmpleado);
        if (usu != null) {
            if (usu.isStatus()) {
                return usu.getContrasena().equals(contra);
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public String nombreUsuario(int noEmpleado) {
        Usuario usu = usuJpa.findUsuarioByNoEmpleado(noEmpleado);
        if (usu != null) {
            return usu.getNombre() + " " + usu.getApellido();

        } else {
            return "---";
        }
    }

    public Usuario buscarUsuario(int idEmpleado) {
        Usuario usu = usuJpa.findUsuario(idEmpleado);
        if (usu != null) {
            return usu;

        } else {
            return null;
        }
    }

    public void crearUsuario(int noEmpleado, String nombre, String apellido, String contrasena, Date fechaIngreso, PuestoEmpleado p, List<Permiso> lp) {
        Usuario usuario = new Usuario(noEmpleado, nombre, apellido, contrasena, fechaIngreso, p, lp);
        usuJpa.create(usuario);
    }

    public PuestoEmpleado obtenerPuesto(int puestoId) {
        return puestoJpa.findPuestoEmpleado(puestoId);
    }

    public List<PuestoEmpleado> listarPuestos() {
        return puestoJpa.findPuestoEmpleadoEntities();
    }

    public List<Permiso> listarPermisos() {
        return permisosJpa.findPermisoEntities();
    }

    public Permiso obtenerPermiso(int permisoId) {
        return permisosJpa.findPermiso(permisoId);
    }

    public Producto obtenerProducto(int codProducto) {
        return productoJpa.findProducto(codProducto);
    }

    public List<Permiso> obtenerListaPermisos(String[] permisos) {
        List<Permiso> lp = new ArrayList<>();
        for (String permisosId : permisos) {
            int id = Integer.parseInt(permisosId);
            Permiso permiso = obtenerPermiso(id);
            if (permiso != null) {
                // Agregar el Permiso a la lista de permisos
                lp.add(permiso);
            }
        }
        return lp;
    }

    public List<Permiso> listarPermisosUsu(int noEmpleado) {
        return usuJpa.findPermisosToUsuario(usuJpa.findUsuarioByNoEmpleado(noEmpleado).getIdEmpleado());
    }

    public List<DatoLinea> traerDatosLinea() {
        return datoLineaJpa.findDatoLineaEntities();
    }

    public void nuevoDatoL(double largo, double ancho, double alto, double peso, double tempSalida, String horaActual, int equipo, int produccion, int usuario, int linea) {

        Linea l = lineaJpa.findLinea(linea);
        Equipo e = equipoJpa.findEquipo(equipo);
        Usuario u = usuJpa.findUsuarioByNoEmpleado(usuario);
        Produccion p = produccionJpa.findProduccion(produccion);
        // Si todo está bien, puedes guardar los datos o realizar las acciones necesarias
        //System.out.println(horaActual + " equipo " + e.getNombreEquipo() + " linea " + l.getNoLinea()
        //        + " produccion " + p.getIdProduccion() + " usuario " + u.getApellido() + ","
        //       + largo + "," + ancho + "," + alto + "," + peso + "," + tempSalida + "," + linea);

        if (l != null || e != null || u != null || p != null) {
            DatoLinea dL = new DatoLinea(largo, ancho, alto, peso, tempSalida, horaActual, l, e, p, u);
            l.addDatoLinea(dL);
            e.addDatoLinea(dL);
            u.addDatoLineatoUsuario(dL);
            p.addDatoLineatoProduccion(dL);

            datoLineaJpa.create(dL);
        } else {
            System.out.println("Error al agregar datos.");
        }

    }

    public List<Merma> listarMerma() {
        return mermaJpa.findMermaEntities();
    }

    public void nuevaMerma(int produccion, int usuario, double deforme, double pegadaOdoble, double sinCorte, double arrugadoDescongelado,
            double abierto, double mediciones, double dorado, double piso, double masa, double charolas, double produccionError, double otro, String observacion) {
        Usuario u = usuJpa.findUsuarioByNoEmpleado(usuario);
        Produccion p = produccionJpa.findProduccion(produccion);

        if (u != null && p != null) {
            Merma m = new Merma(p, u, deforme, pegadaOdoble, pegadaOdoble, arrugadoDescongelado, abierto, mediciones,
                    dorado, piso, masa, charolas, produccionError, otro, observacion);
            u.addMermatoUsuario(m);
            p.addMermatoProduccion(m);
            mermaJpa.create(m);
        } else {
            System.out.println("Error al agregar datos.");
        }
    }

    public void nuevaHpolveo(double harina, int silo, String horaActual, int produccion, int usuario) {
        Usuario u = usuJpa.findUsuarioByNoEmpleado(usuario);
        Produccion p = produccionJpa.findProduccion(produccion);

        if (u != null && p != null) {
            Polveo h = new Polveo(harina,silo, horaActual, p, u);
            u.addPolveotoUsuario(h);
            p.addPolveotoProduccion(h);

            polveoJpa.create(h);
        } else {
            System.out.println("Error al agregar datos.");
        }
    }

    public void nuevoLote(int batchId, int silo, int batidora, String horaDescarga, String horaInicio, String horaFinal, double harinaVal,
            double azucarVal, double tempAguaVal, double tempHarinaVal, double cantidadAguaVal, double tempMasaVal, int produccion, int usuario) {
        Usuario u = usuJpa.findUsuarioByNoEmpleado(usuario);
        Produccion p = produccionJpa.findProduccion(produccion);
        if (u != null && p != null) {
            Lote l = new Lote(batchId, batchId, batidora, horaDescarga, horaInicio, horaFinal, harinaVal, azucarVal, tempAguaVal, tempHarinaVal,
                    cantidadAguaVal, tempMasaVal, p, u);
            u.addLotetoUsuario(l);
            p.addLotetoProduccion(l);

            loteJpa.create(l);
        } else {
            System.out.println("Error al agregar datos.");
        }
    }

    public Producto obtenerProductoPorCodigo(int codigo) {
        return productoJpa.findProducto(codigo);
    }

    public void CrearEditarProducto(Producto p) {
        try {
            Producto pn = productoJpa.findProducto(p.getCodigo());
            if (pn == null) {
                productoJpa.create(p);  // Crea el producto si no existe
            } else {
                productoJpa.edit(p);  // Edita el producto si ya existe
            }
        } catch (Exception e) {
            // Manejo de excepciones
            System.out.println("Error de datos.");
        }
    }

    public List<Comentario> ComentariosDeProduccion(int idProduccion) {
        return comentJpa.findComentarioByProduccion(idProduccion);
    }

    public void nuevoComentario(String comentario, String horaComentario, int idProduccion, int noEmpleado) {
    
        Usuario u = usuJpa.findUsuarioByNoEmpleado(noEmpleado);
        Produccion p = produccionJpa.findProduccion(idProduccion);
        if (u != null && p != null) {
            Comentario c = new Comentario(comentario,horaComentario,p,u);
            u.addComentariotoUsuario(c);
            p.addComentariotoProduccion(c);
            comentJpa.create(c);
        }else {
            System.out.println("Error al agregar datos.");
        }
    }

    public List<Lote> obtenerLotesDeProduccion(Produccion p) {
        return loteJpa.findLoteByProduccion(p);
    }

    public List<Lote> listarLotes(int produccion) {
        
        Produccion p = produccionJpa.findProduccion(produccion);
        return obtenerLotesDeProduccion(p);
    
    }

}
