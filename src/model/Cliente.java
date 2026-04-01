package model;

public class Cliente {

    private String nombre;
    private String apellido;
    private int edad;
    private String telefono;
    private String tipo;

    public Cliente(String nombre, String apellido, int edad,
                   String telefono, String tipo) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.telefono = telefono;
        this.tipo = tipo.toUpperCase().trim();
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDatos() {
        return "Nombre: "   + getNombreCompleto() +
               "\nEdad: "    + edad +
               "\nTeléfono: "+ telefono +
               "\nTipo: "    + (tipo.isEmpty() ? "Sin tipo" : tipo);
    }
}