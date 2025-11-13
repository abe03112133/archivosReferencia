package logica;

import javax.persistence.*;

@Entity
@Table(name = "divisora")
public class Divisora {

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
    private int peso;

    public Divisora() {}

    public Divisora(String usuario, String producto, String fechaHora,
                     int linea, int peso) {
        this.usuario = usuario;
        this.producto = producto;
        this.fechaHora = fechaHora;
        this.linea = linea;
        this.peso = peso;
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

    public int getPeso() { return peso; }
    public void setPeso(int peso) { this.peso = peso; }

    @Override
    public String toString() {
        return "Enfriador{" +
                "id=" + id +
                ", usuario='" + usuario + '\'' +
                ", producto='" + producto + '\'' +
                ", fechaHora='" + fechaHora + '\'' +
                ", peso=" + peso +
                '}';
    }
}
