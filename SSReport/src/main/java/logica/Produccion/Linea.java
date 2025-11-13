package logica.Produccion;

import java.io.Serializable;
import java.util.ArrayList;
import javax.persistence.*;
import java.util.List;
import java.util.Objects;

@Entity
public class Linea implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int noLinea;

    // Relación bidireccional con DatoLinea (Uno a Muchos)
    @OneToMany(mappedBy = "noLinea")
    private List<DatoLinea> datosLinea;

    public Linea() {
    }

    public Linea(int noLinea) {
        this.noLinea = noLinea;
        this.datosLinea = new ArrayList<>();
    }

    // Getters y Setters
    public int getNoLinea() {
        return noLinea;
    }

    public void setNoLinea(int noLinea) {
        this.noLinea = noLinea;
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
        dato.setNoLinea(this);
    }

    // Método para eliminar un dato de línea y mantener la consistencia
    public void removeDatoLinea(DatoLinea dato) {
        datosLinea.remove(dato);
        dato.setNoLinea(null);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Linea linea = (Linea) o;
        return noLinea == linea.noLinea;
    }

    @Override
    public int hashCode() {
        return Objects.hash(noLinea);
    }

}
