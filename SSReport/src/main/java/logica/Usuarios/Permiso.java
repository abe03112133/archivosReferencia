package logica.Usuarios;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.*;

@Entity
public class Permiso implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPermisos;
    private String nombre;  // Nombre del permiso, como "Horno"
    private String descripcion;  // Descripción del permiso
    

    public Permiso() {
    }

    public Permiso(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    
    
    // Getters y setters
    public int getIdPermiso() {
        return idPermisos;
    }

    public void setIdPermiso(int idPermiso) {
        this.idPermisos = idPermiso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    
    
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Permiso perm = (Permiso) o;
        return idPermisos == perm.idPermisos;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPermisos);
    }
    
}
