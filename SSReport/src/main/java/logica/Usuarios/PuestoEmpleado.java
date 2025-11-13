package logica.Usuarios;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.persistence.*;

@Entity
public class PuestoEmpleado implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPuesto;
    
    private int codigo;
    private String puesto;
    
    @OneToMany(mappedBy = "puesto")
    private List<Usuario> usuarios;

    public PuestoEmpleado() {
    }

    public PuestoEmpleado(int codigo, String puesto) {
        this.codigo = codigo;
        this.puesto = puesto;
        this.usuarios = new ArrayList<>();
    }

    
    
    
    
    public int getIdPuesto() {
        return idPuesto;
    }

    public void setIdPuesto(int idPuesto) {
        this.idPuesto = idPuesto;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PuestoEmpleado pEmpleado = (PuestoEmpleado) o;
        return idPuesto == pEmpleado.idPuesto;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPuesto);
    }
    
}

