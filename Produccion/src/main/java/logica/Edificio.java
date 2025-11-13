package logica;

import java.io.Serializable;
import javax.persistence.*;

@Entity
@Table(name = "edificio")
public class Edificio implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 50)
    private String usuario;

    @Column(name = "fecha_hora", nullable = false, length = 50)
    private String fechaHora;

    @Column(nullable = false)
    private int tempE;

    @Column(nullable = false)
    private int humE;

    @Column(nullable = false)
    private int tempR;

    @Column(nullable = false)
    private int humR;

    public Edificio() {
    }

    public Edificio(String usuario, String fechaHora, int tempE, int humE, int tempR, int humR) {
        this.usuario = usuario;
        this.fechaHora = fechaHora;
        this.tempE = tempE;
        this.humE = humE;
        this.tempR = tempR;
        this.humR = humR;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public int getTempE() {
        return tempE;
    }

    public void setTempE(int tempE) {
        this.tempE = tempE;
    }

    public int getHumE() {
        return humE;
    }

    public void setHumE(int humE) {
        this.humE = humE;
    }

    public int getTempR() {
        return tempR;
    }

    public void setTempR(int tempR) {
        this.tempR = tempR;
    }

    public int getHumR() {
        return humR;
    }

    public void setHumR(int humR) {
        this.humR = humR;
    }

    @Override
    public String toString() {
        return "Edificio{"
                + "id=" + id
                + ", usuario='" + usuario + '\''
                + ", fechaHora='" + fechaHora + '\''
                + ", Temperatura de Edificio='" + tempE + '\''
                + ", Humedad de Edificio='" + humE + '\''
                + ", Temperatura del Reposador='" + tempR + '\''
                + ", Humedad del Reposador='" + humR + '\''
                + '}';
    }

}
