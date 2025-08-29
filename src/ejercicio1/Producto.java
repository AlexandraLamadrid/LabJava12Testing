package ejercicio1;

public class Producto {
    private String nombre;
    private double precioBase;
    private double descuento; // en porcentaje

    public Producto(String nombre, double precioBase, double descuento) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.descuento = descuento;
    }

    public double calcularPrecioFinal() {
        return precioBase - (precioBase * descuento / 100);
    }
}
