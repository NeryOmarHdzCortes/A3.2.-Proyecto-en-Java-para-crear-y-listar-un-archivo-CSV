package inventario.de.productos;

public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int existencia;

    public Producto(int id, String nombre, double precio, int existencia) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.existencia = existencia;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getExistencia() {
        return existencia;
    }

    @Override
    public String toString() {
        return id + "," + nombre + "," + precio + "," + existencia;
    }
}