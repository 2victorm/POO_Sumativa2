package modelo;

import modelo.Producto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductoTest {

    @Test
    void crearProducto_asignaAtributosCorrectos() {
        Producto p = new Producto("P001", "Teclado", "Mecánico TKL", 29990, 10);
        assertEquals("P001", p.getCodigo());
        assertEquals("Teclado", p.getNombre());
        assertEquals("Mecánico TKL", p.getDescripcion());
        assertEquals(29990, p.getPrecio());
        assertEquals(10, p.getCantidadStock());
    }

    @Test
    void actualizarPrecio_cambiaValor() {
        Producto p = new Producto("P002", "Mouse", "Óptico", 10000, 5);
        p.actualizarPrecio(12500);
        assertEquals(12500, p.getPrecio());
    }

    @Test
    void setCantidadStock_cambiaValor() {
        Producto p = new Producto("P003", "Base", "Soporte", 8990, 2);
        p.setCantidadStock(7);
        assertEquals(7, p.getCantidadStock());
    }

    @Test
    void actualizarPrecio_negativo_lanzaExcepcion() {
        Producto p = new Producto("P004", "Cargador", "", 15000, 1);
        assertThrows(IllegalArgumentException.class, () -> p.actualizarPrecio(-1));
    }

    @Test
    void setCantidadStock_negativo_lanzaExcepcion() {
        Producto p = new Producto("P005", "SSD", "", 45000, 3);
        assertThrows(IllegalArgumentException.class, () -> p.setCantidadStock(-5));
    }
}
