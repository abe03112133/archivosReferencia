package logica.Produccion;

import java.io.Serializable;
import java.util.ArrayList;
import javax.persistence.*;
import java.util.List;
import java.util.Objects;

@Entity
public class Producto implements Serializable {

    @Id
    private int codigo;

    private String codNombre;
    private String Nombre;
    private double tMasaMin;
    private double tMasaMax;
    
    private double fAlturaMin;
    private double fAlturaMax;
    private double fLargoMin;
    private double fLargoMax;
    private double fAnchoMin;
    private double fAnchoMax;
    private double fPesoMin;
    private double fPesoMax;
    
    private double hAlturaMin;
    private double hAlturaMax;
    private double hLargoMin;
    private double hLargoMax;
    private double hAnchoMin;
    private double hAnchoMax;
    private double hPesoMin;
    private double hPesoMax;
    
    private double tAlturaMin;
    private double tAlturaMax;
    private double tLargoMin;
    private double tLargoMax;
    private double tAnchoMin;
    private double tAnchoMax;
    private double tPesoMin;
    private double tPesoMax;
    
    @OneToMany(mappedBy = "idProducto")
    private List<Produccion> Prod;

    public Producto() {
    }

    public Producto(int codigo, String codNombre, String Nombre) {
        this.codigo = codigo;
        this.codNombre = codNombre;
        this.Nombre = Nombre;
        this.Prod = new ArrayList<>();
    }

    public Producto(int codigo, String codNombre, String Nombre, double tMasaMin, double tMasaMax, 
            double fAlturaMin, double fAlturaMax, double fLargoMin, double fLargoMax, double fAnchoMin, double fAnchoMax, double fPesoMin, double fPesoMax, 
            double hAlturaMin, double hAlturaMax, double hLargoMin, double hLargoMax, double hAnchoMin, double hAnchoMax, double hPesoMin, double hPesoMax, 
            double tAlturaMin, double tAlturaMax, double tLargoMin, double tLargoMax, double tAnchoMin, double tAnchoMax, double tPesoMin, double tPesoMax
            ) {
        this.codigo = codigo;
        this.codNombre = codNombre;
        this.Nombre = Nombre;
        this.tMasaMin = tMasaMin;
        this.tMasaMax = tMasaMax;
        this.fAlturaMin = fAlturaMin;
        this.fAlturaMax = fAlturaMax;
        this.fLargoMin = fLargoMin;
        this.fLargoMax = fLargoMax;
        this.fAnchoMin = fAnchoMin;
        this.fAnchoMax = fAnchoMax;
        this.fPesoMin = fPesoMin;
        this.fPesoMax = fPesoMax;
        this.hAlturaMin = hAlturaMin;
        this.hAlturaMax = hAlturaMax;
        this.hLargoMin = hLargoMin;
        this.hLargoMax = hLargoMax;
        this.hAnchoMin = hAnchoMin;
        this.hAnchoMax = hAnchoMax;
        this.hPesoMin = hPesoMin;
        this.hPesoMax = hPesoMax;
        this.tAlturaMin = tAlturaMin;
        this.tAlturaMax = tAlturaMax;
        this.tLargoMin = tLargoMin;
        this.tLargoMax = tLargoMax;
        this.tAnchoMin = tAnchoMin;
        this.tAnchoMax = tAnchoMax;
        this.tPesoMin = tPesoMin;
        this.tPesoMax = tPesoMax;
        
        this.Prod = new ArrayList<>();
    }
    

    public double gettMasaMin() {
        return tMasaMin;
    }

    public void settMasaMin(double tMasaMin) {
        this.tMasaMin = tMasaMin;
    }

    public double gettMasaMax() {
        return tMasaMax;
    }

    public void settMasaMax(double tMasaMax) {
        this.tMasaMax = tMasaMax;
    }

    public double getfAlturaMin() {
        return fAlturaMin;
    }

    public void setfAlturaMin(double fAlturaMin) {
        this.fAlturaMin = fAlturaMin;
    }

    public double getfAlturaMax() {
        return fAlturaMax;
    }

    public void setfAlturaMax(double fAlturaMax) {
        this.fAlturaMax = fAlturaMax;
    }

    public double getfLargoMin() {
        return fLargoMin;
    }

    public void setfLargoMin(double fLargoMin) {
        this.fLargoMin = fLargoMin;
    }

    public double getfLargoMax() {
        return fLargoMax;
    }

    public void setfLargoMax(double fLargoMax) {
        this.fLargoMax = fLargoMax;
    }

    public double getfAnchoMin() {
        return fAnchoMin;
    }

    public void setfAnchoMin(double fAnchoMin) {
        this.fAnchoMin = fAnchoMin;
    }

    public double getfAnchoMax() {
        return fAnchoMax;
    }

    public void setfAnchoMax(double fAnchoMax) {
        this.fAnchoMax = fAnchoMax;
    }

    public double getfPesoMin() {
        return fPesoMin;
    }

    public void setfPesoMin(double fPesoMin) {
        this.fPesoMin = fPesoMin;
    }

    public double getfPesoMax() {
        return fPesoMax;
    }

    public void setfPesoMax(double fPesoMax) {
        this.fPesoMax = fPesoMax;
    }

    public double gethAlturaMin() {
        return hAlturaMin;
    }

    public void sethAlturaMin(double hAlturaMin) {
        this.hAlturaMin = hAlturaMin;
    }

    public double gethAlturaMax() {
        return hAlturaMax;
    }

    public void sethAlturaMax(double hAlturaMax) {
        this.hAlturaMax = hAlturaMax;
    }

    public double gethLargoMin() {
        return hLargoMin;
    }

    public void sethLargoMin(double hLargoMin) {
        this.hLargoMin = hLargoMin;
    }

    public double gethLargoMax() {
        return hLargoMax;
    }

    public void sethLargoMax(double hLargoMax) {
        this.hLargoMax = hLargoMax;
    }

    public double gethAnchoMin() {
        return hAnchoMin;
    }

    public void sethAnchoMin(double hAnchoMin) {
        this.hAnchoMin = hAnchoMin;
    }

    public double gethAnchoMax() {
        return hAnchoMax;
    }

    public void sethAnchoMax(double hAnchoMax) {
        this.hAnchoMax = hAnchoMax;
    }

    public double gethPesoMin() {
        return hPesoMin;
    }

    public void sethPesoMin(double hPesoMin) {
        this.hPesoMin = hPesoMin;
    }

    public double gethPesoMax() {
        return hPesoMax;
    }

    public void sethPesoMax(double hPesoMax) {
        this.hPesoMax = hPesoMax;
    }

    public double gettAlturaMin() {
        return tAlturaMin;
    }

    public void settAlturaMin(double tAlturaMin) {
        this.tAlturaMin = tAlturaMin;
    }

    public double gettAlturaMax() {
        return tAlturaMax;
    }

    public void settAlturaMax(double tAlturaMax) {
        this.tAlturaMax = tAlturaMax;
    }

    public double gettLargoMin() {
        return tLargoMin;
    }

    public void settLargoMin(double tLargoMin) {
        this.tLargoMin = tLargoMin;
    }

    public double gettLargoMax() {
        return tLargoMax;
    }

    public void settLargoMax(double tLargoMax) {
        this.tLargoMax = tLargoMax;
    }

    public double gettAnchoMin() {
        return tAnchoMin;
    }

    public void settAnchoMin(double tAnchoMin) {
        this.tAnchoMin = tAnchoMin;
    }

    public double gettAnchoMax() {
        return tAnchoMax;
    }

    public void settAnchoMax(double tAnchoMax) {
        this.tAnchoMax = tAnchoMax;
    }

    public double gettPesoMin() {
        return tPesoMin;
    }

    public void settPesoMin(double tPesoMin) {
        this.tPesoMin = tPesoMin;
    }

    public double gettPesoMax() {
        return tPesoMax;
    }

    public void settPesoMax(double tPesoMax) {
        this.tPesoMax = tPesoMax;
    }

    
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getCodNombre() {
        return codNombre;
    }

    public void setCodNombre(String codNombre) {
        this.codNombre = codNombre;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public List<Produccion> getProd() {
        return Prod;
    }

    public void setProd(List<Produccion> Prod) {
        this.Prod = Prod;
    }

    // Método para agregar un dato de línea y mantener la consistencia
    public void addProdtoProtucto(Produccion dato) {
        Prod.add(dato);
        dato.setIdProducto(this);
    }

    // Método para eliminar un dato de línea y mantener la consistencia
    public void removeProdtoProtucto(Produccion dato) {
        Prod.remove(dato);
        dato.setIdProducto(null);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Producto producto = (Producto) o;
        return codigo == producto.codigo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

}
