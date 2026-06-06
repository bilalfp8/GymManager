package bdDAO;

import dominio.Actividad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class ActividadDAO {

    // INSERTAR ACTIVIDAD

    public boolean insertarActividad(
            Actividad actividad
    ) {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "INSERT INTO actividades(nombre, descripcion, nivel, precio) VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(
                    1,
                    actividad.getNombre()
            );

            ps.setString(
                    2,
                    actividad.getDescripcion()
            );

            ps.setString(
                    3,
                    actividad.getNivel()
            );

            ps.setDouble(
                    4,
                    actividad.getPrecio()
            );

            ps.executeUpdate();

            System.out.println(
                    "Actividad insertada"
            );

            return true;

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return false;
    }

    // OBTENER ACTIVIDADES

    public List<Actividad> obtenerActividades() {

        List<Actividad> lista =
                new ArrayList<>();

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT * FROM actividades";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Actividad actividad =
                        new Actividad(

                                rs.getInt("idActividad"),
                                rs.getString("nombre"),
                                rs.getString("descripcion"),
                                rs.getString("nivel"),
                                rs.getDouble("precio")
                        );

                lista.add(actividad);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }
}