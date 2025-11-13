package logica.Produccion;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
import javax.persistence.*;
import logica.Usuarios.Usuario;

@Entity
public class Tarima implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idTarima;
    private int codTarima;
    private String horaAlmacen;

    @Temporal(javax.persistence.TemporalType.DATE)
    private Date fechaSurtido;
    private String tipo;

    @OneToOne
    @JoinColumn(name = "idSlot")
    private Slot idSlot;

    @ManyToOne
    @JoinColumn(name = "id_produccion", nullable = false)
    private Produccion idProduccion;
    
    @ManyToOne
    @JoinColumn(name = "id_empleado")
    private Usuario idEmpleado;

    public Tarima() {
    }

    public Tarima(int codTarima, String horaAlmacen, String tipo) {
        this.codTarima = codTarima;
        this.horaAlmacen = horaAlmacen;
        this.tipo = tipo;
        this.fechaSurtido = null;
    }

    public Tarima(int codTarima, String horaAlmacen, String tipo, Slot idSlot, Produccion idProduccion, Usuario idEmpleado) {
        this.codTarima = codTarima;
        this.horaAlmacen = horaAlmacen;
        this.fechaSurtido = null;
        this.tipo = tipo;
        this.idSlot = idSlot;
        this.idProduccion = idProduccion;
        this.idEmpleado = idEmpleado;
    }

    // Getters and Setters
    public int getIdTarima() {
        return idTarima;
    }

    public void setIdTarima(int idTarima) {
        this.idTarima = idTarima;
    }

    public int getCodTarima() {
        return codTarima;
    }

    public void setCodTarima(int codTarima) {
        this.codTarima = codTarima;
    }

    public String getHoraAlmacen() {
        return horaAlmacen;
    }

    public void setHoraAlmacen(String horaAlmacen) {
        this.horaAlmacen = horaAlmacen;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Slot getIdSlot() {
        return idSlot;
    }

    public void setIdSlot(Slot idSlot) {
        this.idSlot = idSlot;
    }

    public Date getFechaSurtido() {
        return fechaSurtido;
    }

    public void setFechaSurtido(Date fechaSurtido) {
        this.fechaSurtido = fechaSurtido;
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
        Tarima tarima = (Tarima) o;
        return idTarima == tarima.idTarima;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idTarima);
    }

}
