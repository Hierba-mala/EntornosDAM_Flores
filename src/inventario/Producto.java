package inventario;

public class Producto {
    private String id;
    private String nombre;
    private int stock;
    private int stockMinimo;
    private double precioCoste;

    public Producto(String id, String nombre, int stock, int stockMinimo, double precioCoste) {
        this.id = id;
        this.nombre = nombre;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
        this.precioCoste = precioCoste;
    }

    // Getters y Setters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public int getStockMinimo() { return stockMinimo; }
    public double getPrecioCoste() { return precioCoste; }
}