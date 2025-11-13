package logica;

import java.io.Serializable;
import javax.persistence.*;

import javax.persistence.Id;

@Entity
@Table(name = "congelador")
public class Congelador implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 50)
    private String usuario;

    @Column(nullable = false, length = 50)
    private String producto;

    @Column(name = "fecha_hora", nullable = false, length = 50)
    private String fechaHora;

    @Column(nullable = false)
    private int linea;

    @Column(nullable = false)
    private int largo;

    @Column(nullable = false)
    private int ancho;

    @Column(nullable = false)
    private int alto;

    @Column(nullable = false)
    private int peso;

    @Column(name = "temp_salida", nullable = false)
    private int tempSalida;

    public Congelador() {}

    public Congelador(String usuario, String producto, String fechaHora,
                      int linea, int largo, int ancho, int alto, int peso, int tempSalida) {
        this.usuario = usuario;
        this.producto = producto;
        this.fechaHora = fechaHora;
        this.linea = linea;
        this.largo = largo;
        this.ancho = ancho;
        this.alto = alto;
        this.peso = peso;
        this.tempSalida = tempSalida;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getProducto() { return producto; }
    public void setProducto(String producto) { this.producto = producto; }

    public String getFechaHora() { return fechaHora; }
    public void setFechaHora(String fechaHora) { this.fechaHora = fechaHora; }

    public int getLinea() { return linea; }
    public void setLinea(int linea) { this.linea = linea; }

    public int getLargo() { return largo; }
    public void setLargo(int largo) { this.largo = largo; }

    public int getAncho() { return ancho; }
    public void setAncho(int ancho) { this.ancho = ancho; }

    public int getAlto() { return alto; }
    public void setAlto(int alto) { this.alto = alto; }

    public int getPeso() { return peso; }
    public void setPeso(int peso) { this.peso = peso; }

    public int getTempSalida() { return tempSalida; }
    public void setTempSalida(int tempSalida) { this.tempSalida = tempSalida; }

    @Override
    public String toString() {
        return "Congelador{" +
                "id=" + id +
                ", usuario='" + usuario + '\'' +
                ", producto='" + producto + '\'' +
                ", fechaHora='" + fechaHora + '\'' +
                ", linea=" + linea +
                ", largo=" + largo +
                ", ancho=" + ancho +
                ", alto=" + alto +
                ", peso=" + peso +
                ", tempSalida=" + tempSalida +
                '}';
    }
}
