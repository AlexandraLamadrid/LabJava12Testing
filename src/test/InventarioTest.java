package test;

import ejercicio1.Inventario;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventarioTest {

    @Test
    void testAgregarStock() {
        Inventario inv = new Inventario();
        inv.agregarStock(10);
        assertEquals(10, inv.getStock());
    }

    @Test
    void testReducirStockValido() {
        Inventario inv = new Inventario();
        inv.agregarStock(10);
        inv.reducirStock(5);
        assertEquals(5, inv.getStock());
    }

    @Test
    void testReducirStockMayorLanzaExcepcion() {
        Inventario inv = new Inventario();
        inv.agregarStock(5);

        assertThrows(IllegalArgumentException.class, () -> {
            inv.reducirStock(10);
        });
    }
}
