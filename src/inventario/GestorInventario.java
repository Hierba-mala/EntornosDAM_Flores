package inventario;

public class GestorInventario {

    /**
     * Calcula el precio de venta final aplicando un margen.
     * @throws IllegalArgumentException si el margen es negativo.
     */
    public double calcularPrecioVenta(Producto p, double margen) {
        if (margen < 0) {
            throw new IllegalArgumentException("El margen de beneficio no puede ser negativo");
        }
        return p.getPrecioCoste() * (1 + margen);
    }

    /**
     * Gestiona la salida de mercancía.
     * @throws ArithmeticException si no hay stock suficiente (Rotura de stock).
     */
    public void realizarVenta(Producto p, int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad de venta debe ser mayor a cero");
        }
        if (cantidad > p.getStock()) {
            throw new ArithmeticException("Fallo de stock: Existencias insuficientes para la demanda");
        }
        p.setStock(p.getStock() - cantidad);
    }

     // Verifica si el producto ha alcanzado el nivel crítico de reposición.
     
    public boolean alertaReposicion(Producto p) {
        return p.getStock() <= p.getStockMinimo();
    }


     //Valora económicamente el stock actual (Activo circulante).
    
    public double valorarActivoTotal(Producto p) {
        return p.getStock() * p.getPrecioCoste();
    }
}