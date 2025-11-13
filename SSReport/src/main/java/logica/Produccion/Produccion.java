package logica.Produccion;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import javax.persistence.*;

@Entity
public class Produccion implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProduccion;

    @Temporal(javax.persistence.TemporalType.DATE)
    private Date fecha;
    private boolean estado; //true = activa, false = finalizada
    private int sumaTarimas;
    private int sumaLotes;

    @ManyToOne
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto idProducto;

    @OneToMany(mappedBy = "idProduccion")
    private List<DatoLinea> datos;

    @OneToMany(mappedBy = "idProduccion")
    private List<Lote> lotes;

    @OneToMany(mappedBy = "idProduccion")
    private List<Tarima> tarimas;

    @OneToMany(mappedBy = "idProduccion")
    private List<Merma> merma;
    
    @OneToMany(mappedBy = "idProduccion")
    private List<Polveo> polveos;
    
    @OneToMany(mappedBy = "idProduccion")
    private List<Comentario> comentario;
    
    public Produccion() {
    }

    public Produccion(Date fecha, Producto idProducto) {
        this.fecha = fecha;
        this.estado = true;
        this.sumaTarimas=0;
        this.sumaLotes=0;
        this.idProducto = idProducto;
        this.datos = new ArrayList<>();
        this.lotes = new ArrayList<>();
        this.tarimas = new ArrayList<>();
        this.merma = new ArrayList<>();
        this.polveos = new ArrayList<>();
        this.comentario = new ArrayList<>();
    }

    public int getIdProduccion() {
        return idProduccion;
    }

    public void setIdProduccion(int idProduccion) {
        this.idProduccion = idProduccion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Producto getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Producto idProducto) {
        this.idProducto = idProducto;
    }

    public int getSumaTarimas() {
        return sumaTarimas;
    }

    public void setSumaTarimas(int sumaTarimas) {
        this.sumaTarimas = sumaTarimas;
    }

    public int getSumaLotes() {
        return sumaLotes;
    }

    public void setSumaLotes(int sumaLotes) {
        this.sumaLotes = sumaLotes;
    }

    public List<DatoLinea> getDatos() {
        return datos;
    }

    public void setDatos(List<DatoLinea> datos) {
        this.datos = datos;
    }

    // Método para agregar un dato de línea y mantener la consistencia
    public void addDatoLineatoProduccion(DatoLinea dato) {
        datos.add(dato);
        dato.setIdProduccion(this);
    }

    // Método para eliminar un dato de línea y mantener la consistencia
    public void removeDatoLineaFromProduccion(DatoLinea dato) {
        datos.remove(dato);
        dato.setIdProduccion(null);
    }

    public List<Lote> getLotes() {
        return lotes;
    }

    public void setLotes(List<Lote> lotes) {
        this.lotes = lotes;
    }

    // Método para agregar un lote y mantener la consistencia
    public void addLotetoProduccion(Lote dato) {
        lotes.add(dato);
        dato.setIdProduccion(this);
    }

    // Método para eliminar un lote y mantener la consistencia
    public void removeLoteFromProtuccion(Lote dato) {
        lotes.remove(dato);
        dato.setIdProduccion(null);
    }

    public List<Tarima> getTarimas() {
        return tarimas;
    }

    public void setTarimas(List<Tarima> tarimas) {
        this.tarimas = tarimas;
    }

    // Método para agregar un lote y mantener la consistencia
    public void addTarimatoProduccion(Tarima dato) {
        tarimas.add(dato);
        dato.setIdProduccion(this);
    }

    // Método para eliminar un lote y mantener la consistencia
    public void removeTarimaFromProduccion(Tarima dato) {
        tarimas.remove(dato);
        dato.setIdProduccion(null);
    }

    public List<Merma> getMerma() {
        return merma;
    }

    public void setMerma(List<Merma> mermas) {
        this.merma = mermas;
    }

    // Método para agregar un dato de línea y mantener la consistencia
    public void addMermatoProduccion(Merma dato) {
        merma.add(dato);
        dato.setIdProduccion(this);
    }

    // Método para eliminar un dato de línea y mantener la consistencia
    public void removeMermaFromProduccion(Merma dato) {
        merma.remove(dato);
        dato.setIdProduccion(null);
    }

    public List<Polveo> getPolveos() {
        return polveos;
    }

    public void setPolveos(List<Polveo> polveos) {
        this.polveos = polveos;
    }
    
    
    // Método para agregar un dato de línea y mantener la consistencia
    public void addPolveotoProduccion(Polveo dato) {
        polveos.add(dato);
        dato.setIdProduccion(this);
    }

    // Método para eliminar un dato de línea y mantener la consistencia
    public void removePolveoFromProduccion(Polveo dato) {
        polveos.remove(dato);
        dato.setIdProduccion(null);
    }

    public List<Comentario> getComentario() {
        return comentario;
    }

    public void setComentario(List<Comentario> comentario) {
        this.comentario = comentario;
    }
    
    // Método para agregar un dato de línea y mantener la consistencia
    public void addComentariotoProduccion(Comentario dato) {
        comentario.add(dato);
        dato.setIdProduccion(this);
    }

    // Método para eliminar un dato de línea y mantener la consistencia
    public void removeComentarioFromProduccion(Comentario dato) {
        comentario.remove(dato);
        dato.setIdProduccion(null);
    }
    
    
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Produccion produccion = (Produccion) o;
        return idProduccion == produccion.idProduccion;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idProduccion);
    }

}
