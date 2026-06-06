package dominio;

public class Reserva {

    private int idReserva;

    private String dniSocio;

    private int idActividad;

    private String fechaReserva;

    public Reserva(
            int idReserva,
            String dniSocio,
            int idActividad,
            String fechaReserva
    ) {

        this.idReserva = idReserva;
        this.dniSocio = dniSocio;
        this.idActividad = idActividad;
        this.fechaReserva = fechaReserva;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public String getDniSocio() {
        return dniSocio;
    }

    public int getIdActividad() {
        return idActividad;
    }

    public String getFechaReserva() {
        return fechaReserva;
    }
}