package negocio;

import modelo.Producto;

import java.util.*;
import java.util.stream.Collectors;


public class Inventario {
    private final Map<String, Producto> productos = new HashMap<>();

    // Agregar producto (false si ya existe código)
    public boolean agregarProducto(Producto producto) {
        if (producto == null) {
            System.out.println("Error: No se puede agregar un producto nulo.");
            return false;
        }
        String codigo = producto.getCodigo();
        if (productos.containsKey(codigo)) {
            System.out.println("Error: Ya existe un producto con ese código.");
            return false;
        }
        productos.put(codigo, producto);
        return true;
    }

    // Eliminar producto
    public boolean eliminarProducto(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            System.out.println("Error: Código inválido.");
            return false;
        }
        return productos.remove(codigo.trim()) != null;
    }

    // Buscar por código
    public Producto buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) return null;
        return productos.get(codigo.trim());
    }

    // Buscar por nombre (case-insensitive, substring)
    public List<Producto> buscarPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) return List.of();
        String q = nombre.toLowerCase().trim();
        return productos.values().stream()
                .filter(p -> p.getNombre().toLowerCase().contains(q))
                .sorted(Comparator.comparing(Producto::getCodigo))
                .collect(Collectors.toList());
    }

    // Listar todos (orden por código para salida estable)
    public List<Producto> listarProductos() {
        return productos.values().stream()
                .sorted(Comparator.comparing(Producto::getCodigo))
                .collect(Collectors.toList());
    }

    // Generar informe 
    public void generarInforme() {
        if (productos.isEmpty()) {
            System.out.println("(inventario vacío)");
            return;
        }
        System.out.println("\n=== INFORME DE INVENTARIO ===");
        for (Producto p : listarProductos()) {
            System.out.println(p.obtenerDescripcionDetallada());
        }
        System.out.println("Total de productos: " + productos.size());
    }

    // Tamaño 
    public int tamañoInventario() { return productos.size(); }
}
