package GUI;

import bdDAO.ReservaDAO;
import dominio.Reserva;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import java.util.List;

public class ReservaListadoGUI extends JFrame {

    private JTable tabla;

    public ReservaListadoGUI() {

        setTitle("Listado Reservas");

        setSize(700, 400);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);

        iniciarTabla();
    }

    private void iniciarTabla() {

        String[] columnas = {

                "ID Reserva",
                "DNI Socio",
                "ID Actividad",
                "Fecha"
        };

        DefaultTableModel modelo =
                new DefaultTableModel();

        modelo.setColumnIdentifiers(columnas);

        ReservaDAO dao =
                new ReservaDAO();

        List<Reserva> lista =
                dao.obtenerReservas();

        for (Reserva reserva : lista) {

            modelo.addRow(new Object[]{

                    reserva.getIdReserva(),
                    reserva.getDniSocio(),
                    reserva.getIdActividad(),
                    reserva.getFechaReserva()
            });
        }

        tabla =
                new JTable(modelo);

        JScrollPane scroll =
                new JScrollPane(tabla);

        add(scroll);
    }
}