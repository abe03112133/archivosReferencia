package logica.Produccion;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.*;
import logica.Usuarios.Usuario;

@Entity
public class Merma implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMerma;
    
    
    @ManyToOne
    @JoinColumn(name = "id_produccion", nullable = false)
    private Produccion idProduccion;
    
    @ManyToOne
    @JoinColumn(name = "id_empleado")
    private Usuario idEmpleado;
    
    private double deforme;
    private double pegadaOdoble;
    private double sinCorte;
    private double arrugadoDescongelado;
    private double abierto;
    private double mediciones;
    private double dorado;
    private double piso;
    private double masa;
    private double charolas;
    private double produccion;
    private double otro;
    private double total;
    private String observacion;

    public Merma() {
    }

    public Merma(Produccion idProduccion, Usuario idEmpleado, double deforme, double pegadaOdoble, double sinCorte, double arrugadoDescongelado,
            double abierto, double mediciones, double dorado, double piso, double masa, double charolas, double produccion, double otro, String observacion) {
        
        this.idProduccion = idProduccion;
        this.idEmpleado = idEmpleado;
        this.deforme = deforme;
        this.pegadaOdoble = pegadaOdoble;
        this.sinCorte = sinCorte;
        this.arrugadoDescongelado = arrugadoDescongelado;
        this.abierto = abierto;
        this.mediciones = mediciones;
        this.dorado = dorado;
        this.piso = piso;
        this.masa = masa;
        this.charolas = charolas;
        this.produccion = produccion;
        this.otro = otro;
        this.observacion = observacion;
        this.total=deforme+pegadaOdoble+sinCorte+arrugadoDescongelado+abierto+mediciones+dorado+piso+masa+charolas+produccion+otro;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public int getIdMerma() {
        return idMerma;
    }

    public void setIdMerma(int idMerma) {
        this.idMerma = idMerma;
    }

    public Produccion getIdProduccion() {
        return idProduccion;
    }

    public void setIdProduccion(Produccion idProduccion) {
        this.idProduccion = idProduccion;
    }

    public double getDeforme() {
        return deforme;
    }

    public void setDeforme(double deforme) {
        this.deforme = deforme;
    }

    public double getPegadaOdoble() {
        return pegadaOdoble;
    }

    public void setPegadaOdoble(double pegadaOdoble) {
        this.pegadaOdoble = pegadaOdoble;
    }

    public double getSinCorte() {
        return sinCorte;
    }

    public void setSinCorte(double sinCorte) {
        this.sinCorte = sinCorte;
    }

    public double getArrugadoDescongelado() {
        return arrugadoDescongelado;
    }

    public void setArrugadoDescongelado(double arrugadoDescongelado) {
        this.arrugadoDescongelado = arrugadoDescongelado;
    }

    public double getAbierto() {
        return abierto;
    }

    public void setAbierto(double abierto) {
        this.abierto = abierto;
    }

    public double getMediciones() {
        return mediciones;
    }

    public void setMediciones(double mediciones) {
        this.mediciones = mediciones;
    }

    public double getDorado() {
        return dorado;
    }

    public void setDorado(double dorado) {
        this.dorado = dorado;
    }

    public double getPiso() {
        return piso;
    }

    public void setPiso(double piso) {
        this.piso = piso;
    }

    public double getMasa() {
        return masa;
    }

    public void setMasa(double masa) {
        this.masa = masa;
    }

    public double getCharolas() {
        return charolas;
    }

    public void setCharolas(double charolas) {
        this.charolas = charolas;
    }

    public double getProduccion() {
        return produccion;
    }

    public void setProduccion(double produccion) {
        this.produccion = produccion;
    }

    public double getOtro() {
        return otro;
    }

    public void setOtro(double otro) {
        this.otro = otro;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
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
        Merma perm = (Merma) o;
        return idMerma == perm.idMerma;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMerma);
    }
    
}
