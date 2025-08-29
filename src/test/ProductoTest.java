package test;

import ejercicio1.Producto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    void testProductoSinDescuento() {
        Producto p = new Producto("Laptop", 1000, 0);
        assertEquals(1000, p.calcularPrecioFinal());
    }

    @Test
    void testProductoCon10Descuento() {
        Producto p = new Producto("Celular", 500, 10);
        assertEquals(450, p.calcularPrecioFinal());
    }

    @Test
    void testProductoCon50Descuento() {
        Producto p = new Producto("Tablet", 200, 50);
        assertEquals(100, p.calcularPrecioFinal());
    }
}
