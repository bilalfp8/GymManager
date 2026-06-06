package dominio;

public class Usuario {

    protected String dni;
    protected String nombre;
    protected String apellido;
    protected String telefono;
    protected String email;

    public Usuario(String dni, String nombre,
                   String apellido, String telefono,
                   String email) {

        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }
    
    public String getApellido() {
        return apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }
}