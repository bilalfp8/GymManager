package GUI;

import bdDAO.ReservaDAO;
import dominio.Reserva;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class ReservaAltaGUI extends JFrame {

    private JTextField txtDniSocio;
    private JTextField txtIdActividad;
    private JTextField txtFecha;

    private JButton btnRegistrar;

    public ReservaAltaGUI() {

        setTitle("Alta Reserva");

        setSize(400, 300);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);

        setLayout(null);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel lblDni =
                new JLabel("DNI Socio:");

        lblDni.setBounds(30, 30, 100, 30);

        add(lblDni);

        txtDniSocio =
                new JTextField();

        txtDniSocio.setBounds(150, 30, 180, 30);

        add(txtDniSocio);

        JLabel lblActividad =
                new JLabel("ID Actividad:");

        lblActividad.setBounds(30, 90, 100, 30);

        add(lblActividad);

        txtIdActividad =
                new JTextField();

        txtIdActividad.setBounds(150, 90, 180, 30);

        add(txtIdActividad);

        JLabel lblFecha =
                new JLabel("Fecha:");

        lblFecha.setBounds(30, 150, 100, 30);

        add(lblFecha);

        txtFecha =
                new JTextField();

        txtFecha.setBounds(150, 150, 180, 30);

        add(txtFecha);

        btnRegistrar =
                new JButton("Registrar");

        btnRegistrar.setBounds(120, 210, 140, 40);

        add(btnRegistrar);

        btnRegistrar.addActionListener(e -> {

            registrarReserva();
        });
    }

    private void registrarReserva() {

        try {

            // VALIDACIONES

            if (txtDniSocio.getText().isEmpty()
                    || txtIdActividad.getText().isEmpty()
                    || txtFecha.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Completa todos los campos"
                );

                return;
            }

            int idActividad =
                    Integer.parseInt(
                            txtIdActividad.getText()
                    );

            if (idActividad <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "ID Actividad inválido"
                );

                return;
            }

            Reserva reserva =
                    new Reserva(

                            0,
                            txtDniSocio.getText(),
                            idActividad,
                            txtFecha.getText()
                    );

            ReservaDAO dao =
                    new ReservaDAO();

            dao.insertarReserva(
                    reserva
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Reserva registrada correctamente"
            );

            // LIMPIAR CAMPOS

            txtDniSocio.setText("");
            txtIdActividad.setText("");
            txtFecha.setText("");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "ID Actividad debe ser numérico"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }
}