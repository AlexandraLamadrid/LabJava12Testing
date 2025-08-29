package ejercicio1;

public class Inventario {
    private int stock;

    public Inventario() {
        this.stock = 0;
    }

    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            stock += cantidad;
        }
    }

    public void reducirStock(int cantidad) {
        if (cantidad > stock) {
            throw new IllegalArgumentException("No hay suficiente stock disponible");
        }
        stock -= cantidad;
    }

    public int getStock() {
        return stock;
    }
}
