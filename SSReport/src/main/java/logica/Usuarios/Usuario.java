package logica.Usuarios;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import javax.persistence.*;
import logica.Produccion.*;

@Entity
public class Usuario implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idEmpleado;
    private int noEmpleado;
    private String nombre;
    private String apellido;
    private String contrasena;
    private boolean status; // true activo,  false inactivo.

    @Temporal(javax.persistence.TemporalType.DATE)
    private Date ingreso;

    @ManyToOne
    @JoinColumn(name = "id_puesto", nullable = false)
    private PuestoEmpleado puesto;

    @ManyToMany
    @JoinTable(
        name = "usuario_permisos", 
        joinColumns = @JoinColumn(name = "id_usuario"), 
        inverseJoinColumns = @JoinColumn(name = "id_permiso")
    )
    private List<Permiso> permisos = new ArrayList<>();

    
    @OneToMany(mappedBy = "idEmpleado")
    private List<DatoLinea> datos;

    @OneToMany(mappedBy = "idEmpleado")
    private List<Lote> lotes;

    @OneToMany(mappedBy = "idEmpleado")
    private List<Tarima> tarimas;

    @OneToMany(mappedBy = "idEmpleado")
    private List<Merma> merma;
    
    @OneToMany(mappedBy = "idEmpleado")
    private List<Polveo> polveos;
    
    @OneToMany(mappedBy = "idEmpleado")
    private List<Comentario> comentario;
    
    public Usuario() {
    }

    public Usuario(int noEmpleado, String nombre, String apellido, String contrasena, Date ingreso, PuestoEmpleado puesto, List<Permiso> permisos) {
        this.noEmpleado = noEmpleado;
        this.nombre = nombre;
        this.apellido = apellido;
        this.contrasena = contrasena;
        this.ingreso = ingreso;
        this.puesto = puesto;
        this.permisos = permisos;
        this.status = true;
        this.datos = new ArrayList<>();
        this.lotes = new ArrayList<>();
        this.tarimas = new ArrayList<>();
        this.merma = new ArrayList<>();
        this.polveos = new ArrayList<>();
        this.comentario = new ArrayList<>();
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    } 
    
    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public int getNoEmpleado() {
        return noEmpleado;
    }

    public void setNoEmpleado(int noEmpleado) {
        this.noEmpleado = noEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Date getIngreso() {
        return ingreso;
    }

    public void setIngreso(Date ingreso) {
        this.ingreso = ingreso;
    }

    public PuestoEmpleado getPuesto() {
        return puesto;
    }

    public void setPuesto(PuestoEmpleado puesto) {
        this.puesto = puesto;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    
    public List<Permiso> getPermisos() {
        return permisos;
    }

    public void setPermisos(List<Permiso> permisos) {
        this.permisos = permisos;
    }

    public List<Comentario> getComentario() {
        return comentario;
    }

    public void setComentario(List<Comentario> comentario) {
        this.comentario = comentario;
    }   
    
    // Método para agregar un dato de línea y mantener la consistencia
    public void addComentariotoUsuario(Comentario dato) {
        comentario.add(dato);
        dato.setIdEmpleado(this);
    }

    // Método para eliminar un dato de línea y mantener la consistencia
    public void removeComentarioFromUsuario(Comentario dato) {
        comentario.remove(dato);
        dato.setIdEmpleado(null);
    }
    
    public List<DatoLinea> getDatos() {
        return datos;
    }

    public void setDatos(List<DatoLinea> datos) {
        this.datos = datos;
    }

    // Método para agregar un dato de línea y mantener la consistencia
    public void addDatoLineatoUsuario(DatoLinea dato) {
        datos.add(dato);
        dato.setIdEmpleado(this);
    }

    // Método para eliminar un dato de línea y mantener la consistencia
    public void removeDatoLineaFromUsuario(DatoLinea dato) {
        datos.remove(dato);
        dato.setIdEmpleado(null);
    }

    public List<Lote> getLotes() {
        return lotes;
    }

    public void setLotes(List<Lote> lotes) {
        this.lotes = lotes;
    }

    // Método para agregar un lote y mantener la consistencia
    public void addLotetoUsuario(Lote dato) {
        lotes.add(dato);
        dato.setIdEmpleado(this);
    }

    // Método para eliminar un lote y mantener la consistencia
    public void removeLoteFromUsuario(Lote dato) {
        lotes.remove(dato);
        dato.setIdEmpleado(null);
    }

    public List<Tarima> getTarimas() {
        return tarimas;
    }

    public void setTarimas(List<Tarima> tarimas) {
        this.tarimas = tarimas;
    }

    // Método para agregar un lote y mantener la consistencia
    public void addTarimatoUsuario(Tarima dato) {
        tarimas.add(dato);
        dato.setIdEmpleado(this);
    }

    // Método para eliminar un lote y mantener la consistencia
    public void removeTarimaFromUsuario(Tarima dato) {
        tarimas.remove(dato);
        dato.setIdEmpleado(null);
    }

    public List<Merma> getMerma() {
        return merma;
    }

    public void setMerma(List<Merma> mermas) {
        this.merma = mermas;
    }

    // Método para agregar un dato de línea y mantener la consistencia
    public void addMermatoUsuario(Merma dato) {
        merma.add(dato);
        dato.setIdEmpleado(this);
    }

    // Método para eliminar un dato de línea y mantener la consistencia
    public void removeMermaFromUsuario(Merma dato) {
        merma.remove(dato);
        dato.setIdEmpleado(null);
    }
    
    
    public List<Polveo> getPolveos() {
        return polveos;
    }

    public void setPolveos(List<Polveo> polveos) {
        this.polveos = polveos;
    }
    
    
    // Método para agregar un dato de línea y mantener la consistencia
    public void addPolveotoUsuario(Polveo dato) {
        polveos.add(dato);
        dato.setIdEmpleado(this);
    }

    // Método para eliminar un dato de línea y mantener la consistencia
    public void removePolveoFromUsuario(Polveo dato) {
        polveos.remove(dato);
        dato.setIdEmpleado(null);
    }
    
 
    
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Usuario usuario = (Usuario) o;
        return idEmpleado == usuario.idEmpleado;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEmpleado);
    }

}
