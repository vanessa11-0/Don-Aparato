package dto;

public class EmpleadoDTO {
	
	private int id;
	private String nombre;
	private String apellido;
    private String cargo;
    private double salario;
    private String telefono;
    private String email;
    private String fechaIngreso;
    
    public EmpleadoDTO() {}

	public EmpleadoDTO(int id, String nombre, String apellido, String cargo, double salario, String telefono,
			String email, String fechaIngreso) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.apellido = apellido;
		this.cargo = cargo;
		this.salario = salario;
		this.telefono = telefono;
		this.email = email;
		this.fechaIngreso = fechaIngreso;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFechaIngreso() {
		return fechaIngreso;
	}

	public void setFechaIngreso(String fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}
    
    public String getNombreCompleto() {
    	return nombre + " " + apellido; 
    }

	@Override
	public String toString() {
		return "EmpleadoDTO [id=" + id + ", nombre=" + nombre + ", apellido=" + apellido + ", cargo=" + cargo
				+ ", salario=" + salario + ", telefono=" + telefono + ", email=" + email + ", fechaIngreso="
				+ fechaIngreso + "]";
	}

}
