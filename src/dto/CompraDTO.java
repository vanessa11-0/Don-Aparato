package dto;

public class CompraDTO {
	private int id;
    private int idCliente;
    private int idProducto;
    private int idEmpleado;
    private int cantidad;
    private double valorUnitario;
    private double descuento;
    private double totalPagar;
    private String fechaCompra;
    
    private String nombreCliente;
    private String nombreProducto;
    private String nombreEmpleado;
    
    public CompraDTO() {}
    
    

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}

	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public int getIdEmpleado() {
		return idEmpleado;
	}

	public void setIdEmpleado(int idEmpleado) {
		this.idEmpleado = idEmpleado;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public double getValorUnitario() {
		return valorUnitario;
	}

	public void setValorUnitario(double valorUnitario) {
		this.valorUnitario = valorUnitario;
	}

	public double getDescuento() {
		return descuento;
	}

	public void setDescuento(double descuento) {
		this.descuento = descuento;
	}

	public double getTotalPagar() {
		return totalPagar;
	}

	public void setTotalPagar(double totalPagar) {
		this.totalPagar = totalPagar;
	}

	public String getFechaCompra() {
		return fechaCompra;
	}

	public void setFechaCompra(String fechaCompra) {
		this.fechaCompra = fechaCompra;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getNombreProducto() {
		return nombreProducto;
	}

	public void setNombreProducto(String nombreProducto) {
		this.nombreProducto = nombreProducto;
	}

	public String getNombreEmpleado() {
		return nombreEmpleado;
	}

	public void setNombreEmpleado(String nombreEmpleado) {
		this.nombreEmpleado = nombreEmpleado;
	}



	@Override
	public String toString() {
		return "CompraDTO [id=" + id + ", idCliente=" + idCliente + ", idProducto=" + idProducto + ", idEmpleado="
				+ idEmpleado + ", cantidad=" + cantidad + ", valorUnitario=" + valorUnitario + ", descuento="
				+ descuento + ", totalPagar=" + totalPagar + ", fechaCompra=" + fechaCompra + ", nombreCliente="
				+ nombreCliente + ", nombreProducto=" + nombreProducto + ", nombreEmpleado=" + nombreEmpleado + "]";
	}

}
