package bdDAO;

import dominio.Socio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class SocioDAO {

    // INSERT

    public boolean insertarSocio(Socio socio) {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "INSERT INTO socios VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, socio.getDni());
            ps.setString(2, socio.getNombre());
            ps.setString(3, socio.getApellido());
            ps.setString(4, socio.getTelefono());
            ps.setString(5, socio.getEmail());
            ps.setString(6, socio.getFechaAlta());
            ps.setString(7, socio.getEstado());
            ps.setString(8, socio.getTipoPlan());

            ps.executeUpdate();

            System.out.println("Socio insertado");

            return true;

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return false;
        }
    }

    // SELECT

    public void listarSocios() {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT * FROM socios";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        "DNI: " + rs.getString("dni")
                );

                System.out.println(
                        "Nombre: " + rs.getString("nombre")
                );

                System.out.println(
                        "Apellido: " + rs.getString("apellido")
                );

                System.out.println("-------------------");
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // UPDATE

    public boolean actualizarTelefono(
            String dni,
            String nuevoTelefono
    ) {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "UPDATE socios SET telefono = ? WHERE dni = ?";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, nuevoTelefono);
            ps.setString(2, dni);

            int filas =
                    ps.executeUpdate();

            if (filas > 0) {

                System.out.println(
                        "Socio actualizado"
                );

                return true;
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return false;
    }

    // DELETE

    public boolean eliminarSocio(String dni) {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "DELETE FROM socios WHERE dni = ?";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, dni);

            int filas =
                    ps.executeUpdate();

            if (filas > 0) {

                System.out.println(
                        "Socio eliminado"
                );

                return true;
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return false;
    }

    // OBTENER SOCIOS PARA JTABLE

    public List<Socio> obtenerSocios() {

        List<Socio> lista =
                new ArrayList<>();

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT * FROM socios";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Socio socio =
                        new Socio(

                                rs.getString("dni"),
                                rs.getString("nombre"),
                                rs.getString("apellido"),
                                rs.getString("telefono"),
                                rs.getString("email"),
                                rs.getString("fechaAlta"),
                                rs.getString("estado"),
                                rs.getString("tipoPlan")
                        );

                lista.add(socio);
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        return lista;
    }
}