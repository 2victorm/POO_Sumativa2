package modelo;

import java.util.Objects;

public class Producto {
    private final String codigo;    
    private String nombre;
    private String descripcion;
    private double precio;
    private int cantidadStock;

    public Producto(String codigo, String nombre, String descripcion, double precio, int cantidadStock) {
        if (codigo == null || codigo.isBlank()) throw new IllegalArgumentException("Código inválido");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre inválido");
        if (precio < 0) throw new IllegalArgumentException("El precio no puede ser negativo");
        if (cantidadStock < 0) throw new IllegalArgumentException("El stock no puede ser negativo");

        this.codigo = codigo.trim();
        this.nombre = nombre.trim();
        this.descripcion = (descripcion == null ? "" : descripcion.trim());
        this.precio = precio;
        this.cantidadStock = cantidadStock;
    }

    public String getCodigo() { return codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre inválido");
        this.nombre = nombre.trim();
    }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) {
        this.descripcion = (descripcion == null ? "" : descripcion.trim());
    }

    public double getPrecio() { return precio; }
    public void actualizarPrecio(double nuevoPrecio) {
        if (nuevoPrecio < 0) throw new IllegalArgumentException("El precio no puede ser negativo");
        this.precio = nuevoPrecio;
    }

    public int getCantidadStock() { return cantidadStock; }
    public void setCantidadStock(int cantidadStock) {
        if (cantidadStock < 0) throw new IllegalArgumentException("El stock no puede ser negativo");
        this.cantidadStock = cantidadStock;
    }

    public String obtenerDescripcionDetallada() {
        String desc = (descripcion == null || descripcion.isBlank()) ? "(sin descripción)" : descripcion;
        return String.format("Código: %s | Nombre: %s | Descripción: %s | Precio: $%.2f | Stock: %d",
                codigo, nombre, desc, precio, cantidadStock);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Producto)) return false;
        Producto that = (Producto) o;
        return codigo.equals(that.codigo);
    }

    @Override
    public int hashCode() { return Objects.hash(codigo); }

    @Override
    public String toString() { return obtenerDescripcionDetallada(); }
}
