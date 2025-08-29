package test;

import ejercicio1.Carrito;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CarritoTest {

    @Test
    void testCarritoVacio() {
        Carrito carrito = new Carrito();
        assertTrue(carrito.estaVacio());
    }

    @Test
    void testAgregarUnProducto() {
        Carrito carrito = new Carrito();
        carrito.agregarProducto("Zapatos");
        assertFalse(carrito.estaVacio());
    }

    @Test
    void testCantidadProductos() {
        Carrito carrito = new Carrito();
        carrito.agregarProducto("Camisa");
        carrito.agregarProducto("Pantalón");
        carrito.agregarProducto("Gorra");
        assertEquals(3, carrito.getCantidadProductos());
    }
}
