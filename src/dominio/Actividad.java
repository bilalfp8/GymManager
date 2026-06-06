package dominio;

public class Actividad {

    private int idActividad;

    private String nombre;
    private String descripcion;
    private String nivel;
    private double precio;

    public Actividad(
            int idActividad,
            String nombre,
            String descripcion,
            String nivel,
            double precio
    ) {

        this.idActividad = idActividad;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.nivel = nivel;
        this.precio = precio;
    }

    public int getIdActividad() {
        return idActividad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getNivel() {
        return nivel;
    }

    public double getPrecio() {
        return precio;
    }
}