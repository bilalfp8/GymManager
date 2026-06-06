package GUI;

import bdDAO.SocioDAO;
import dominio.Socio;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import java.util.List;

public class SocioListadoGUI extends JFrame {

    private JTable tabla;

    public SocioListadoGUI() {

        setTitle("Listado Socios");

        setSize(700, 400);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        iniciarTabla();
    }

    private void iniciarTabla() {

        String[] columnas = {

                "DNI",
                "Nombre",
                "Apellido",
                "Telefono",
                "Email"
        };

        DefaultTableModel modelo =
                new DefaultTableModel();

        modelo.setColumnIdentifiers(columnas);

        SocioDAO dao =
                new SocioDAO();

        List<Socio> lista =
                dao.obtenerSocios();

        for (Socio socio : lista) {

            modelo.addRow(new Object[]{

                    socio.getDni(),
                    socio.getNombre(),
                    socio.getApellido(),
                    socio.getTelefono(),
                    socio.getEmail()
            });
        }

        tabla =
                new JTable(modelo);

        JScrollPane scroll =
                new JScrollPane(tabla);

        add(scroll);
    }
}