
package logica.Produccion;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.*;
import logica.Usuarios.Usuario;

@Entity
public class Comentario implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idComentario;
    private String texto;
    private String horaComentario;
    
    @ManyToOne
    @JoinColumn(name = "id_produccion", nullable = false)
    private Produccion idProduccion;

    @ManyToOne
    @JoinColumn(name = "id_empleado")
    private Usuario idEmpleado;

    public Comentario() {
    }

    public Comentario(String texto, String horaComentario, Produccion idProduccion, Usuario idEmpleado) {
        this.texto = texto;
        this.horaComentario = horaComentario;
        this.idProduccion = idProduccion;
        this.idEmpleado = idEmpleado;
    }

    public int getIdComentario() {
        return idComentario;
    }

    public void setIdComentario(int idComentario) {
        this.idComentario = idComentario;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getHoraComentario() {
        return horaComentario;
    }

    public void setHoraComentario(String horaComentario) {
        this.horaComentario = horaComentario;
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
        Comentario coment = (Comentario) o;
        return idComentario == coment.idComentario;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idComentario);
    }
    
    
    
}
