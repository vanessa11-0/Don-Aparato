package model;

public class Producto {
	
	private String nombre;
    private String descripcion;
    private double precio;
    private int stock;
    private String categoria;
    
    public Producto(String nombre, String descripcion, double precio, int stock, String categoria) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }
    
    public boolean hayStock(int cantidadRequerida) {
        return stock >= cantidadRequerida;
    }
    
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int    getStock() { return stock; }
    public String getCategoria() { return categoria; }
    public String getDescripcion() { return descripcion; }
 
    public String getDatos() {
        return "Producto: " + nombre +
               "\nCategoria: " + categoria +
               "\nPrecio: $" + String.format("%.2f", precio) +
               "\nStock: " + stock +
               "\nDescripcion: " + descripcion;
    }

}
