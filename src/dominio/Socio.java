package dominio;

public class Socio extends Usuario {

	private String fechaAlta;
	private String estado;
	private String tipoPlan;

	public Socio(String dni, String nombre, String apellido, String telefono, String email, String fechaAlta,
			String estado, String tipoPlan) {

		super(dni, nombre, apellido, telefono, email);

		this.fechaAlta = fechaAlta;
		this.estado = estado;
		this.tipoPlan = tipoPlan;
	}

	public String getFechaAlta() {
		return fechaAlta;
	}

	public String getEstado() {
		return estado;
	}

	public String getTipoPlan() {
		return tipoPlan;
	}
	
	@Override
	public String toString() {

	    return "Socio{" +
	            "dni='" + dni + '\'' +
	            ", nombre='" + nombre + '\'' +
	            ", apellido='" + apellido + '\'' +
	            ", telefono='" + telefono + '\'' +
	            ", email='" + email + '\'' +
	            ", fechaAlta='" + fechaAlta + '\'' +
	            ", estado='" + estado + '\'' +
	            ", tipoPlan='" + tipoPlan + '\'' +
	            '}';
	}
}