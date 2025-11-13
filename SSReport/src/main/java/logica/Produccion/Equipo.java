package logica.Produccion;

import java.io.Serializable;
import java.util.ArrayList;
import javax.persistence.*;
import java.util.List;
import java.util.Objects;

@Entity
public class Equipo implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idEquipo;

    private String nombreEquipo;

    // Relación bidireccional con DatoLinea (Uno a Muchos)
    @OneToMany(mappedBy = "equipo")
    private List<DatoLinea> datosLinea;

    public Equipo() {
    }

    public Equipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
        this.datosLinea = new ArrayList<>();
    }

    // Getters y Setters
    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public List<DatoLinea> getDatosLinea() {
        return datosLinea;
    }

    public void setDatosLinea(List<DatoLinea> datosLinea) {
        this.datosLinea = datosLinea;
    }

    // Método para agregar un dato de línea y mantener la consistencia
    public void addDatoLinea(DatoLinea dato) {
        datosLinea.add(dato);
        dato.setEquipo(this);
    }

    // Método para eliminar un dato de línea y mantener la consistencia
    public void removeDatoLinea(DatoLinea dato) {
        datosLinea.remove(dato);
        dato.setEquipo(null);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Equipo equipo = (Equipo) o;
        return idEquipo == equipo.idEquipo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEquipo);
    }

}
