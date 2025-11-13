package logica.Produccion;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.*;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import logica.Usuarios.Usuario;

@Entity
public class Polveo implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPolveo;

    private double harina;
    private int silo;
    private String horaDescarga;

    @ManyToOne
    @JoinColumn(name = "id_produccion", nullable = false)
    private Produccion idProduccion;

    @ManyToOne
    @JoinColumn(name = "id_empleado")
    private Usuario idEmpleado;

    public Polveo() {
    }

    public Polveo(double harina, int silo, String horaDescarga, Produccion idProduccion, Usuario idEmpleado) {
        this.harina = harina;
        this.silo = silo;
        this.horaDescarga = horaDescarga;
        this.idProduccion = idProduccion;
        this.idEmpleado = idEmpleado;
    }

    public int getSilo() {
        return silo;
    }

    public void setSilo(int silo) {
        this.silo = silo;
    }

    public int getIdPolveo() {
        return idPolveo;
    }

    public void setIdPolveo(int idPolveo) {
        this.idPolveo = idPolveo;
    }

    public double getHarina() {
        return harina;
    }

    public void setHarina(double harina) {
        this.harina = harina;
    }

    public String getHoraDescarga() {
        return horaDescarga;
    }

    public void setHoraDescarga(String horaDescarga) {
        this.horaDescarga = horaDescarga;
    }

    public Produccion getIdProduccion() {
        return idProduccion;
    }

    public void setIdProduccion(Produccion idProduccion) {
        this.idProduccion = idProduccion;
    }

    public Usuario getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Usuario idEmpleado) {
        this.idEmpleado = idEmpleado;
    }
    
    
    
    
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Polveo polveo = (Polveo) o;
        return idPolveo == polveo.idPolveo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPolveo);
    }

}
