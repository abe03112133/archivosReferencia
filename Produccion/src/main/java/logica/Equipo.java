package logica;

import java.io.Serializable;
import javax.persistence.*;

@Entity
@Table(name = "equipos")
public class Equipo implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String usuario;
    private String fechaHora;

    private String tempProofer;
    private String humedadProofer;
    private String tiempoMinProofer;
    private String tiempoSegProofer;
    private String cortadora;

    private String tempHorno1;
    private String tempHorno2;
    private String tempHorno3;
    private String tempHorno4;

    private String salidaHorno1;
    private String salidaHorno2;
    private String salidaHorno3;
    private String salidaHorno4;

    private String valvula1;
    private String valvula2;
    private String valvula3;
    private String valvula4;
    private String valvula5;

    private String tiempoMinHorno;
    private String tiempoSegHorno;
    private String tiempoMinEnfriador;
    private String tiempoSegEnfriador;

    private String tempCongelador;
    private String tiempoMinCongelador;
    private String tiempoSegCongelador;

    public Equipo() {
    }

    public Equipo(String usuario, String fechaHora, String tempProofer, String humedadProofer, String tiempoMinProofer, String tiempoSegProofer, String cortadora, String tempHorno1, String tempHorno2, String tempHorno3, String tempHorno4, String salidaHorno1, String salidaHorno2, String salidaHorno3, String salidaHorno4, String valvula1, String valvula2, String valvula3, String valvula4, String valvula5, String tiempoMinHorno, String tiempoSegHorno, String tiempoMinEnfriador, String tiempoSegEnfriador, String tempCongelador, String tiempoMinCongelador, String tiempoSegCongelador) {
        this.usuario = usuario;
        this.fechaHora = fechaHora;
        this.tempProofer = tempProofer;
        this.humedadProofer = humedadProofer;
        this.tiempoMinProofer = tiempoMinProofer;
        this.tiempoSegProofer = tiempoSegProofer;
        this.cortadora = cortadora;
        this.tempHorno1 = tempHorno1;
        this.tempHorno2 = tempHorno2;
        this.tempHorno3 = tempHorno3;
        this.tempHorno4 = tempHorno4;
        this.salidaHorno1 = salidaHorno1;
        this.salidaHorno2 = salidaHorno2;
        this.salidaHorno3 = salidaHorno3;
        this.salidaHorno4 = salidaHorno4;
        this.valvula1 = valvula1;
        this.valvula2 = valvula2;
        this.valvula3 = valvula3;
        this.valvula4 = valvula4;
        this.valvula5 = valvula5;
        this.tiempoMinHorno = tiempoMinHorno;
        this.tiempoSegHorno = tiempoSegHorno;
        this.tiempoMinEnfriador = tiempoMinEnfriador;
        this.tiempoSegEnfriador = tiempoSegEnfriador;
        this.tempCongelador = tempCongelador;
        this.tiempoMinCongelador = tiempoMinCongelador;
        this.tiempoSegCongelador = tiempoSegCongelador;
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

    public String getTempProofer() {
        return tempProofer;
    }

    public void setTempProofer(String tempProofer) {
        this.tempProofer = tempProofer;
    }

    public String getHumedadProofer() {
        return humedadProofer;
    }

    public void setHumedadProofer(String humedadProofer) {
        this.humedadProofer = humedadProofer;
    }

    public String getTiempoMinProofer() {
        return tiempoMinProofer;
    }

    public void setTiempoMinProofer(String tiempoMinProofer) {
        this.tiempoMinProofer = tiempoMinProofer;
    }

    public String getTiempoSegProofer() {
        return tiempoSegProofer;
    }

    public void setTiempoSegProofer(String tiempoSegProofer) {
        this.tiempoSegProofer = tiempoSegProofer;
    }

    public String getCortadora() {
        return cortadora;
    }

    public void setCortadora(String cortadora) {
        this.cortadora = cortadora;
    }

    public String getTempHorno1() {
        return tempHorno1;
    }

    public void setTempHorno1(String tempHorno1) {
        this.tempHorno1 = tempHorno1;
    }

    public String getTempHorno2() {
        return tempHorno2;
    }

    public void setTempHorno2(String tempHorno2) {
        this.tempHorno2 = tempHorno2;
    }

    public String getTempHorno3() {
        return tempHorno3;
    }

    public void setTempHorno3(String tempHorno3) {
        this.tempHorno3 = tempHorno3;
    }

    public String getTempHorno4() {
        return tempHorno4;
    }

    public void setTempHorno4(String tempHorno4) {
        this.tempHorno4 = tempHorno4;
    }

    public String getSalidaHorno1() {
        return salidaHorno1;
    }

    public void setSalidaHorno1(String salidaHorno1) {
        this.salidaHorno1 = salidaHorno1;
    }

    public String getSalidaHorno2() {
        return salidaHorno2;
    }

    public void setSalidaHorno2(String salidaHorno2) {
        this.salidaHorno2 = salidaHorno2;
    }

    public String getSalidaHorno3() {
        return salidaHorno3;
    }

    public void setSalidaHorno3(String salidaHorno3) {
        this.salidaHorno3 = salidaHorno3;
    }

    public String getSalidaHorno4() {
        return salidaHorno4;
    }

    public void setSalidaHorno4(String salidaHorno4) {
        this.salidaHorno4 = salidaHorno4;
    }

    public String getValvula1() {
        return valvula1;
    }

    public void setValvula1(String valvula1) {
        this.valvula1 = valvula1;
    }

    public String getValvula2() {
        return valvula2;
    }

    public void setValvula2(String valvula2) {
        this.valvula2 = valvula2;
    }

    public String getValvula3() {
        return valvula3;
    }

    public void setValvula3(String valvula3) {
        this.valvula3 = valvula3;
    }

    public String getValvula4() {
        return valvula4;
    }

    public void setValvula4(String valvula4) {
        this.valvula4 = valvula4;
    }

    public String getValvula5() {
        return valvula5;
    }

    public void setValvula5(String valvula5) {
        this.valvula5 = valvula5;
    }

    public String getTiempoMinHorno() {
        return tiempoMinHorno;
    }

    public void setTiempoMinHorno(String tiempoMinHorno) {
        this.tiempoMinHorno = tiempoMinHorno;
    }

    public String getTiempoSegHorno() {
        return tiempoSegHorno;
    }

    public void setTiempoSegHorno(String tiempoSegHorno) {
        this.tiempoSegHorno = tiempoSegHorno;
    }

    public String getTiempoMinEnfriador() {
        return tiempoMinEnfriador;
    }

    public void setTiempoMinEnfriador(String tiempoMinEnfriador) {
        this.tiempoMinEnfriador = tiempoMinEnfriador;
    }

    public String getTiempoSegEnfriador() {
        return tiempoSegEnfriador;
    }

    public void setTiempoSegEnfriador(String tiempoSegEnfriador) {
        this.tiempoSegEnfriador = tiempoSegEnfriador;
    }

    public String getTempCongelador() {
        return tempCongelador;
    }

    public void setTempCongelador(String tempCongelador) {
        this.tempCongelador = tempCongelador;
    }

    public String getTiempoMinCongelador() {
        return tiempoMinCongelador;
    }

    public void setTiempoMinCongelador(String tiempoMinCongelador) {
        this.tiempoMinCongelador = tiempoMinCongelador;
    }

    public String getTiempoSegCongelador() {
        return tiempoSegCongelador;
    }

    public void setTiempoSegCongelador(String tiempoSegCongelador) {
        this.tiempoSegCongelador = tiempoSegCongelador;
    }

    @Override
    public String toString() {
        return "Equipo{"
                + "id=" + id
                + ", usuario='" + usuario + '\''
                + ", fechaHora='" + fechaHora + '\''
                + ", tempProofer='" + tempProofer + '\''
                + ", humedadProofer='" + humedadProofer + '\''
                + ", tiempoMinProofer='" + tiempoMinProofer + '\''
                + ", tiempoSegProofer='" + tiempoSegProofer + '\''
                + ", cortadora='" + cortadora + '\''
                + ", tempHorno1='" + tempHorno1 + '\''
                + ", tempHorno2='" + tempHorno2 + '\''
                + ", tempHorno3='" + tempHorno3 + '\''
                + ", tempHorno4='" + tempHorno4 + '\''
                + ", salidaHorno1='" + salidaHorno1 + '\''
                + ", salidaHorno2='" + salidaHorno2 + '\''
                + ", salidaHorno3='" + salidaHorno3 + '\''
                + ", salidaHorno4='" + salidaHorno4 + '\''
                + ", valvula1='" + valvula1 + '\''
                + ", valvula2='" + valvula2 + '\''
                + ", valvula3='" + valvula3 + '\''
                + ", valvula4='" + valvula4 + '\''
                + ", valvula5='" + valvula5 + '\''
                + ", tiempoMinHorno='" + tiempoMinHorno + '\''
                + ", tiempoSegHorno='" + tiempoSegHorno + '\''
                + ", tiempoMinEnfriador='" + tiempoMinEnfriador + '\''
                + ", tiempoSegEnfriador='" + tiempoSegEnfriador + '\''
                + ", tempCongelador='" + tempCongelador + '\''
                + ", tiempoMinCongelador='" + tiempoMinCongelador + '\''
                + ", tiempoSegCongelador='" + tiempoSegCongelador + '\''
                + '}';
    }

}
