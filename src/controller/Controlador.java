package controller;

import model.Cliente;
import model.Compra;

public class Controlador {

    private Cliente cliente;

    public String realizarCompra(String nombre, String apellido, int edad,
                                 String telefono, String tipo,
                                 String producto, double valor, int cantidad) {

        cliente = new Cliente(nombre, apellido, edad, telefono, tipo);

        Compra compra = new Compra(producto, valor, cantidad, cliente);

        return compra.obtenerMensaje();
    }

    public String mostrarCliente() {
        if (cliente == null) {
            return "Primero realiza una compra.";
        }
        return cliente.getDatos();
    }

    public void limpiar() {
        cliente = null;
    }
}