package interfaz;

import java.util.Scanner;
import java.util.List;
import modelo.Producto;
import negocio.Inventario;

public class MenuPrincipal {
    private static final Inventario inventario = new Inventario();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = -1; // fuerza "opción no válida"
            }

            switch (opcion) {
                case 1 -> agregarProducto();
                case 2 -> actualizarProducto();      // actualiza precio o stock
                case 3 -> eliminarProducto();
                case 4 -> buscarProductoPorNombre();
                case 5 -> listarProductos();
                case 6 -> generarInforme();
                case 7 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 7);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE GESTIÓN DE INVENTARIO ===");
        System.out.println("1. Agregar producto");
        System.out.println("2. Actualizar producto (precio/stock)");
        System.out.println("3. Eliminar producto");
        System.out.println("4. Buscar producto por nombre");
        System.out.println("5. Listar todos los productos");
        System.out.println("6. Generar informe");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void agregarProducto() {
        System.out.println("\n--- AGREGAR PRODUCTO ---");
        System.out.print("Código: ");
        String codigo = scanner.nextLine().trim();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine().trim();

        double precio;
        int stock;
        try {
            System.out.print("Precio: ");
            precio = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Stock: ");
            stock = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar valores numéricos válidos.");
            return;
        }

        try {
            Producto nuevoProducto = new Producto(codigo, nombre, descripcion, precio, stock);
            boolean ok = inventario.agregarProducto(nuevoProducto);
            System.out.println(ok ? "Producto agregado exitosamente."
                                  : "No se pudo agregar (código duplicado).");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private static void actualizarProducto() {
        System.out.println("\n--- ACTUALIZAR PRODUCTO ---");
        System.out.print("Ingrese el código del producto: ");
        String codigo = scanner.nextLine().trim();
        Producto producto = inventario.buscarPorCodigo(codigo);

        if (producto == null) {
            System.out.println("Producto no encontrado.");
            return;
        }

        System.out.println("Producto actual: " + producto.obtenerDescripcionDetallada());
        System.out.println("¿Qué desea actualizar? 1) Precio  2) Stock");
        String sel = scanner.nextLine().trim();

        switch (sel) {
            case "1" -> {
                System.out.print("Nuevo precio: ");
                try {
                    double nuevoPrecio = Double.parseDouble(scanner.nextLine().trim());
                    producto.actualizarPrecio(nuevoPrecio);
                    System.out.println("Precio actualizado exitosamente.");
                } catch (NumberFormatException e) {
                    System.out.println("Error: Ingrese un precio válido.");
                } catch (IllegalArgumentException e) {
                    System.out.println("❌ " + e.getMessage());
                }
            }
            case "2" -> {
                System.out.print("Nuevo stock: ");
                try {
                    int nuevoStock = Integer.parseInt(scanner.nextLine().trim());
                    producto.setCantidadStock(nuevoStock);
                    System.out.println("Stock actualizado exitosamente.");
                } catch (NumberFormatException e) {
                    System.out.println("Error: Ingrese un stock válido.");
                } catch (IllegalArgumentException e) {
                    System.out.println("❌ " + e.getMessage());
                }
            }
            default -> System.out.println("Opción no válida.");
        }
    }

    private static void eliminarProducto() {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");
        System.out.print("Ingrese el código del producto a eliminar: ");
        String codigo = scanner.nextLine().trim();

        boolean ok = inventario.eliminarProducto(codigo);
        System.out.println(ok ? "Producto eliminado exitosamente."
                              : "No se pudo eliminar el producto.");
    }

    private static void buscarProductoPorNombre() {
        System.out.println("\n--- BUSCAR PRODUCTO POR NOMBRE ---");
        System.out.print("Ingrese el nombre a buscar: ");
        String nombre = scanner.nextLine().trim();

        List<Producto> resultados = inventario.buscarPorNombre(nombre);
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron productos.");
        } else {
            System.out.println("Resultados de la búsqueda:");
            for (Producto p : resultados) {
                System.out.println(p.obtenerDescripcionDetallada());
            }
        }
    }

    private static void listarProductos() {
        System.out.println("\n--- LISTA DE PRODUCTOS ---");
        List<Producto> productos = inventario.listarProductos();
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.");
        } else {
            for (Producto p : productos) {
                System.out.println(p.obtenerDescripcionDetallada());
            }
        }
    }

    private static void generarInforme() {
        System.out.println("\n--- GENERANDO INFORME ---");
        inventario.generarInforme(); // imprime dentro del método
    }
}
