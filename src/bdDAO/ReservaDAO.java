package bdDAO;

import dominio.Reserva;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {

    public boolean insertarReserva(
            Reserva reserva
    ) {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "INSERT INTO reservas(dniSocio, idActividad, fechaReserva) VALUES (?, ?, ?)";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(
                    1,
                    reserva.getDniSocio()
            );

            ps.setInt(
                    2,
                    reserva.getIdActividad()
            );

            ps.setString(
                    3,
                    reserva.getFechaReserva()
            );

            ps.executeUpdate();

            System.out.println(
                    "Reserva insertada"
            );

            return true;

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return false;
    }
    
    public List<Reserva> obtenerReservas() {

        List<Reserva> lista =
                new ArrayList<>();

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT * FROM reservas";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Reserva reserva =
                        new Reserva(

                                rs.getInt("idReserva"),
                                rs.getString("dniSocio"),
                                rs.getInt("idActividad"),
                                rs.getString("fechaReserva")
                        );

                lista.add(reserva);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }
}