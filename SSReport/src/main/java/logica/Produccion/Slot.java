package logica.Produccion;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.*;

@Entity
public class Slot implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idSlot;
    private String codSlot;
    private boolean estado; // true = ocupado, false = libre
    private boolean tipo;  // true = dinamico, false = fijo
    private int numero;
    private int nivel;
    // Representamos los 9 espacios como un arreglo de booleanos
    private boolean[] espacios = new boolean[9];  // false = libre, true = ocupado

    @Version
    private int version;  // Campo para control de concurrencia

    @OneToOne(mappedBy = "idSlot")
    private Tarima tarima;

    public Slot() {
        for (int i = 0; i < 9; i++) {
            espacios[i] = false; // false significa libre
        }
    }

    public Slot(String codSlot, boolean estado, boolean tipo, int numero, int nivel, Tarima tarima) {
        this.codSlot = codSlot;
        this.estado = estado;
        this.tipo = tipo;
        this.numero = numero;
        this.nivel = nivel;
        this.tarima = tarima;
        for (int i = 0; i < 9; i++) {
            espacios[i] = false; // false significa libre
        }
    }

    // Métodos para obtener y asignar los espacios.
    public boolean[] getEspacios() {
        return espacios;
    }

    public void setEspacios(boolean[] espacios) {
        this.espacios = espacios;
    }

    // Asignar un espacio específico
    public boolean asignarEspacio(int espacio) {
        if (espacio >= 0 && espacio < 9 && !this.espacios[espacio]) {
            this.espacios[espacio] = true;  // Marcar como ocupado
            return true;
        }
        return false;  // Si el espacio ya está ocupado o es inválido
    }

    // Obtener el siguiente espacio libre
    public int obtenerSiguienteEspacioLibre() {
        for (int i = 0; i < 9; i++) {
            if (!this.espacios[i]) {
                return i;  // Retorna el primer espacio libre encontrado
            }
        }
        return -1;  // Si no hay espacios libres
    }

    public int getIdSlot() {
        return idSlot;
    }

    public void setIdSlot(int idSlot) {
        this.idSlot = idSlot;
    }

    public String getCodSlot() {
        return codSlot;
    }

    public void setCodSlot(String codSlot) {
        this.codSlot = codSlot;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public boolean isTipo() {
        return tipo;
    }

    public void setTipo(boolean tipo) {
        this.tipo = tipo;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public Tarima getTarima() {
        return tarima;
    }

    public void setTarima(Tarima tarima) {
        this.tarima = tarima;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Slot slot = (Slot) o;
        return idSlot == slot.idSlot;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idSlot);
    }

}
