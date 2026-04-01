package model;

public class Compra {

    private String producto;
    private double valorUnitario;
    private int cantidad;
    private Cliente cliente;

    public Compra(String producto, double valorUnitario,
                  int cantidad, Cliente cliente) {

        this.producto = producto;
        this.valorUnitario = valorUnitario;
        this.cantidad = cantidad;
        this.cliente = cliente;
    }

    public double calcularTotal() {
        return valorUnitario * cantidad;
    }

    public double calcularDescuento() {
        double total = calcularTotal();

        switch (cliente.getTipo()) {
            case "A": return total * 0.40;
            case "B": return total * 0.20;
            case "C": return total * 0.10;
            default:  return 0;
        }
    }

    public double calcularTotalPagar() {
        return calcularTotal() - calcularDescuento();
    }

    public String obtenerMensaje() {

        double total = calcularTotal();
        double descuento = calcularDescuento();

        String mensajeDescuento = descuento == 0
                ? "No se le realiza descuento"
                : String.format("Descuento: $%.2f", descuento);

        return "Cliente: " + cliente.getNombreCompleto() +
               "\nTipo: " + (cliente.getTipo().isEmpty() ? "Sin tipo" : cliente.getTipo()) +
               "\nProducto: " + producto +
               String.format("\nTotal: $%.2f", total) +
               "\n" + mensajeDescuento +
               String.format("\nTotal a pagar: $%.2f", calcularTotalPagar());
    }
}