package logica.Produccion;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.*;
import logica.Usuarios.Usuario;

@Entity
public class Lote implements Serializable {

    @Id
    private int batchId;

    private int silo;
    private int batidora;
    private String horaDescarga;
    private String horaInicioBatido;
    private String horaFinalBatido;
    private double harina;
    private double azucar;
    private double tempAgua;
    private double tempHarina;
    private double cantAgua;
    private double tempFinal;

    @ManyToOne
    @JoinColumn(name = "id_produccion", nullable = false)
    private Produccion idProduccion;

    @ManyToOne
    @JoinColumn(name = "id_empleado")
    private Usuario idEmpleado;
    
    public Lote() {
    }

    public Lote(int batchId, int silo, int batidora, String horaDescarga, 
            String horaInicioBatido, String horaFinalBatido, double harina, 
            double azucar, double tempAgua, double tempHarina, double cantAgua, 
            double tempFinal, Produccion idProduccion, Usuario idEmpleado) {
        this.batchId = batchId;
        this.silo = silo;
        this.batidora = batidora;
        this.horaDescarga = horaDescarga;
        this.horaInicioBatido = horaInicioBatido;
        this.horaFinalBatido = horaFinalBatido;
        this.harina = harina;
        this.azucar = azucar;
        this.tempAgua = tempAgua;
        this.tempHarina = tempHarina;
        this.cantAgua = cantAgua;
        this.tempFinal = tempFinal;
        this.idProduccion = idProduccion;
        this.idEmpleado = idEmpleado;
    }

    public int getBatchId() {
        return batchId;
    }

    public void setBatchId(int batchId) {
        this.batchId = batchId;
    }

    public int getSilo() {
        return silo;
    }

    public void setSilo(int silo) {
        this.silo = silo;
    }

    public int getBatidora() {
        return batidora;
    }

    public void setBatidora(int batidora) {
        this.batidora = batidora;
    }

    public String getHoraDescarga() {
        return horaDescarga;
    }

    public void setHoraDescarga(String horaDescarga) {
        this.horaDescarga = horaDescarga;
    }

    public String getHoraInicioBatido() {
        return horaInicioBatido;
    }

    public void setHoraInicioBatido(String horaInicioBatido) {
        this.horaInicioBatido = horaInicioBatido;
    }

    public String getHoraFinalBatido() {
        return horaFinalBatido;
    }

    public void setHoraFinalBatido(String horaFinalBatido) {
        this.horaFinalBatido = horaFinalBatido;
    }

    public double getHarina() {
        return harina;
    }

    public void setHarina(double harina) {
        this.harina = harina;
    }

    public double getAzucar() {
        return azucar;
    }

    public void setAzucar(double azucar) {
        this.azucar = azucar;
    }

    public double getTempAgua() {
        return tempAgua;
    }

    public void setTempAgua(double tempAgua) {
        this.tempAgua = tempAgua;
    }

    public double getTempHarina() {
        return tempHarina;
    }

    public void setTempHarina(double tempHarina) {
        this.tempHarina = tempHarina;
    }

    public double getCantAgua() {
        return cantAgua;
    }

    public void setCantAgua(double cantAgua) {
        this.cantAgua = cantAgua;
    }

    public double getTempFinal() {
        return tempFinal;
    }

    public void setTempFinal(double tempFinal) {
        this.tempFinal = tempFinal;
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
        Lote lote = (Lote) o;
        return batchId == lote.batchId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(batchId);
    }

}
