
import java.util.Objects;
public class Croissant {


    private int id;
    private String nombre;
    private double precio;
    private String relleno;
    private boolean edicionLimitada;
    public Croissant(String nombre) {
        this.nombre = nombre;
    }
    public Croissant(int id, String nombre, String relleno, double precio, boolean EdicionLimitada) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.edicionLimitada = EdicionLimitada;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getRelleno() {
        return relleno;
    }
    public void setRelleno(String relleno) {
        this.relleno = relleno;
    }
    public boolean isEdicionLimitada() {
        return edicionLimitada;
    }
    public void setEdicionLimitada(boolean edicionLimitada) {
        this.edicionLimitada = edicionLimitada;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Relleno: " + relleno + " | Edicion Limitada: " + edicionLimitada + " | Precio: " + precio;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Croissant croissant = (Croissant) o;
        return id == croissant.id;
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }



}
