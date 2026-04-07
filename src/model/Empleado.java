package model;

public class Empleado {
	
	private String nombre;
    private String apellido;
    private String cargo;
    private double salario;
    private String telefono;
    private String email;
    
    public Empleado(String nombre, String apellido, String cargo,
            double salario, String telefono, String email) {
    	this.nombre = nombre;
    	this.apellido = apellido;
    	this.cargo = cargo;
    	this.salario = salario;
    	this.telefono = telefono;
    	this.email = email;
    }
    
    public String getNombreCompleto() { return nombre + " " + apellido; }
    public String getCargo() { return cargo; }
    public double getSalario() { return salario; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    
    public String getDatos() {
        return "Empleado: "  + getNombreCompleto() +
               "\nCargo: "   + cargo +
               "\nSalario: $"+ String.format("%.2f", salario) +
               "\nTelefono: "+ telefono +
               "\nEmail: "   + email;
    } 
}
