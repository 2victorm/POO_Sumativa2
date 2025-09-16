package negocio;

import modelo.Producto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import negocio.Inventario;

import static org.junit.jupiter.api.Assertions.*;

class InventarioTest {

    private Inventario inv;

    @BeforeEach
    void setUp() {
        inv = new Inventario();
    }

    @Test
    void agregarProducto_ok() {
        boolean ok = inv.agregarProducto(new Producto("A1", "Laptop", "Ryzen 7", 500000, 3));
        assertTrue(ok);
        assertNotNull(inv.buscarPorCodigo("A1"));
    }

    @Test
    void agregarProducto_nulo_retornaFalse() {
        boolean ok = inv.agregarProducto(null);
        assertFalse(ok);
    }

    @Test
    void eliminar_existente_remueveYNoEsta() {
        inv.agregarProducto(new Producto("B1", "Mouse", "", 9990, 10));
        assertTrue(inv.eliminarProducto("B1"));
        assertNull(inv.buscarPorCodigo("B1"));
    }

    @Test
    void eliminar_inexistente_retornaFalse() {
        assertFalse(inv.eliminarProducto("NO-EXISTE"));
    }

    @Test
    void buscarPorNombre_coincidenciasCorrectas() {
        inv.agregarProducto(new Producto("C1", "Laptop", "Ryzen", 500000, 3));
        inv.agregarProducto(new Producto("C2", "Base Laptop", "", 9990, 10));
        inv.agregarProducto(new Producto("C3", "Mouse", "", 5000, 5));

        List<Producto> r = inv.buscarPorNombre("laptop");
        assertEquals(2, r.size());
        assertTrue(r.stream().anyMatch(p -> p.getCodigo().equals("C1")));
        assertTrue(r.stream().anyMatch(p -> p.getCodigo().equals("C2")));
    }

    @Test
    void buscarPorNombre_inexistente_listaVacia() {
        inv.agregarProducto(new Producto("D1", "Teclado", "", 15000, 4));
        List<Producto> r = inv.buscarPorNombre("impresora");
        assertTrue(r.isEmpty());
    }

    @Test
    void listarTodos_contieneTodosLosProductos() {
        inv.agregarProducto(new Producto("E1", "Item1", "", 1, 1));
        inv.agregarProducto(new Producto("E2", "Item2", "", 2, 2));
        inv.agregarProducto(new Producto("E3", "Item3", "", 3, 3));

        List<Producto> lista = inv.listarProductos();
        assertEquals(3, lista.size());
        assertTrue(lista.stream().anyMatch(p -> p.getCodigo().equals("E1")));
        assertTrue(lista.stream().anyMatch(p -> p.getCodigo().equals("E2")));
        assertTrue(lista.stream().anyMatch(p -> p.getCodigo().equals("E3")));
    }
}
