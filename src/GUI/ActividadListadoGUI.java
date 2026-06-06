package GUI;

import bdDAO.ActividadDAO;
import dominio.Actividad;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import java.util.List;

public class ActividadListadoGUI extends JFrame {

    private JTable tabla;

    public ActividadListadoGUI() {

        setTitle("Listado Actividades");

        setSize(700, 400);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);

        iniciarTabla();
    }

    private void iniciarTabla() {

        String[] columnas = {

                "ID",
                "Nombre",
                "Descripción",
                "Nivel",
                "Precio"
        };

        DefaultTableModel modelo =
                new DefaultTableModel();

        modelo.setColumnIdentifiers(columnas);

        ActividadDAO dao =
                new ActividadDAO();

        List<Actividad> lista =
                dao.obtenerActividades();

        for (Actividad actividad : lista) {

            modelo.addRow(new Object[]{

                    actividad.getIdActividad(),
                    actividad.getNombre(),
                    actividad.getDescripcion(),
                    actividad.getNivel(),
                    actividad.getPrecio()
            });
        }

        tabla =
                new JTable(modelo);

        JScrollPane scroll =
                new JScrollPane(tabla);

        add(scroll);
    }
}