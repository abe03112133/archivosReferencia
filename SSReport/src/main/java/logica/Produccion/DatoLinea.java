package logica.Produccion;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Entity;
import javax.persistence.*;
import logica.Usuarios.Usuario;

@Entity
public class DatoLinea implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDatoLinea;
    private double largo;
    private double ancho;
    private double alto;
    private double peso;
    private double temSalida;
    private String horaRevision;

    @ManyToOne
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

    @ManyToOne
    @JoinColumn(name = "id_produccion")
    private Produccion idProduccion;

    @ManyToOne
    @JoinColumn(name = "id_empleado")
    private Usuario idEmpleado;
    
    @ManyToOne
    @JoinColumn(name = "id_linea")
    private Linea noLinea;

    public DatoLinea() {
    }

    public DatoLinea(double largo, double ancho, double alto, double peso, double temSalida, String horaRevision) {
        this.largo = largo;
        this.ancho = ancho;
        this.alto = alto;
        this.peso = peso;
        this.temSalida = temSalida;
        this.horaRevision = horaRevision;
    }

    public DatoLinea(double largo, double ancho, double alto, double peso, double temSalida, String horaRevision, Linea noLinea,
                                                                    Equipo equipo, Produccion idProduccion, Usuario idEmpleado) {
        this.largo = largo;
        this.ancho = ancho;
        this.alto = alto;
        this.peso = peso;
        this.temSalida = temSalida;
        this.horaRevision = horaRevision;
        this.noLinea = noLinea;
        this.equipo = equipo;
        this.idProduccion = idProduccion;
        this.idEmpleado = idEmpleado;
    }

    public int getIdDatoLinea() {
        return idDatoLinea;
    }

    public void setIdDatoLinea(int idDatoLinea) {
        this.idDatoLinea = idDatoLinea;
    }

    public double getLargo() {
        return largo;
    }

    public void setLargo(double largo) {
        this.largo = largo;
    }

    public double getAncho() {
        return ancho;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    public double getAlto() {
        return alto;
    }

    public void setAlto(double alto) {
        this.alto = alto;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getTemSalida() {
        return temSalida;
    }

    public void setTemSalida(double temSalida) {
        this.temSalida = temSalida;
    }

    public String getHoraRevision() {
        return horaRevision;
    }

    public void setHoraRevision(String horaRevision) {
        this.horaRevision = horaRevision;
    }

    public Linea getNoLinea() {
        return noLinea;
    }

    public void setNoLinea(Linea noLinea) {
        this.noLinea = noLinea;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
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
        DatoLinea datoLinea = (DatoLinea) o;
        return idDatoLinea == datoLinea.idDatoLinea;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDatoLinea);
    }

}
