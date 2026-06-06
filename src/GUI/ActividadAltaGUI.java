package GUI;

import bdDAO.ActividadDAO;
import dominio.Actividad;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class ActividadAltaGUI extends JFrame {

    private JTextField txtNombre;
    private JTextField txtDescripcion;
    private JTextField txtNivel;
    private JTextField txtPrecio;

    private JButton btnRegistrar;

    public ActividadAltaGUI() {

        setTitle("Alta Actividad");

        setSize(400, 350);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);

        setLayout(null);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel lblNombre =
                new JLabel("Nombre:");

        lblNombre.setBounds(30, 30, 100, 30);

        add(lblNombre);

        txtNombre =
                new JTextField();

        txtNombre.setBounds(150, 30, 180, 30);

        add(txtNombre);

        JLabel lblDescripcion =
                new JLabel("Descripción:");

        lblDescripcion.setBounds(30, 80, 100, 30);

        add(lblDescripcion);

        txtDescripcion =
                new JTextField();

        txtDescripcion.setBounds(150, 80, 180, 30);

        add(txtDescripcion);

        JLabel lblNivel =
                new JLabel("Nivel:");

        lblNivel.setBounds(30, 130, 100, 30);

        add(lblNivel);

        txtNivel =
                new JTextField();

        txtNivel.setBounds(150, 130, 180, 30);

        add(txtNivel);

        JLabel lblPrecio =
                new JLabel("Precio:");

        lblPrecio.setBounds(30, 180, 100, 30);

        add(lblPrecio);

        txtPrecio =
                new JTextField();

        txtPrecio.setBounds(150, 180, 180, 30);

        add(txtPrecio);

        btnRegistrar =
                new JButton("Registrar");

        btnRegistrar.setBounds(120, 240, 140, 40);

        add(btnRegistrar);

        btnRegistrar.addActionListener(e -> {

            registrarActividad();
        });
    }

    private void registrarActividad() {

        try {

            // VALIDACIONES

            if (txtNombre.getText().isEmpty()
                    || txtDescripcion.getText().isEmpty()
                    || txtNivel.getText().isEmpty()
                    || txtPrecio.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Completa todos los campos"
                );

                return;
            }

            double precio =
                    Double.parseDouble(
                            txtPrecio.getText()
                    );

            if (precio < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "El precio no puede ser negativo"
                );

                return;
            }

            Actividad actividad =
                    new Actividad(

                            0,
                            txtNombre.getText(),
                            txtDescripcion.getText(),
                            txtNivel.getText(),
                            precio
                    );

            ActividadDAO dao =
                    new ActividadDAO();

            dao.insertarActividad(
                    actividad
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Actividad registrada correctamente"
            );

            // LIMPIAR CAMPOS

            txtNombre.setText("");
            txtDescripcion.setText("");
            txtNivel.setText("");
            txtPrecio.setText("");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "El precio debe ser numérico"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }
}