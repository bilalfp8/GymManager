package GUI;

import bdDAO.SocioDAO;
import dominio.Socio;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class SocioAltaGUI extends JFrame {

    private JTextField txtDni;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtTelefono;
    private JTextField txtEmail;

    private JButton btnRegistrar;

    public SocioAltaGUI() {

        setTitle("Alta Socio");

        setSize(400, 400);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        setLayout(null);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel lblDni =
                new JLabel("DNI:");

        lblDni.setBounds(30, 30, 100, 30);

        add(lblDni);

        txtDni =
                new JTextField();

        txtDni.setBounds(150, 30, 180, 30);

        add(txtDni);

        JLabel lblNombre =
                new JLabel("Nombre:");

        lblNombre.setBounds(30, 80, 100, 30);

        add(lblNombre);

        txtNombre =
                new JTextField();

        txtNombre.setBounds(150, 80, 180, 30);

        add(txtNombre);

        JLabel lblApellido =
                new JLabel("Apellido:");

        lblApellido.setBounds(30, 130, 100, 30);

        add(lblApellido);

        txtApellido =
                new JTextField();

        txtApellido.setBounds(150, 130, 180, 30);

        add(txtApellido);

        JLabel lblTelefono =
                new JLabel("Teléfono:");

        lblTelefono.setBounds(30, 180, 100, 30);

        add(lblTelefono);

        txtTelefono =
                new JTextField();

        txtTelefono.setBounds(150, 180, 180, 30);

        add(txtTelefono);

        JLabel lblEmail =
                new JLabel("Email:");

        lblEmail.setBounds(30, 230, 100, 30);

        add(lblEmail);

        txtEmail =
                new JTextField();

        txtEmail.setBounds(150, 230, 180, 30);

        add(txtEmail);

        btnRegistrar =
                new JButton("Registrar");

        btnRegistrar.setBounds(120, 300, 140, 40);

        add(btnRegistrar);

        btnRegistrar.addActionListener(e -> {

            registrarSocio();

        });
    }

    private void registrarSocio() {

        try {

            // VALIDACIONES

            if (txtDni.getText().isEmpty()
                    || txtNombre.getText().isEmpty()
                    || txtApellido.getText().isEmpty()
                    || txtTelefono.getText().isEmpty()
                    || txtEmail.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Completa todos los campos"
                );

                return;
            }

            Socio socio =
                    new Socio(

                            txtDni.getText(),
                            txtNombre.getText(),
                            txtApellido.getText(),
                            txtTelefono.getText(),
                            txtEmail.getText(),
                            "2026-05-17",
                            "Activo",
                            "Full"
                    );

            SocioDAO dao =
                    new SocioDAO();

            dao.insertarSocio(socio);

            JOptionPane.showMessageDialog(
                    this,
                    "Socio registrado correctamente"
            );

            // LIMPIAR CAMPOS

            txtDni.setText("");
            txtNombre.setText("");
            txtApellido.setText("");
            txtTelefono.setText("");
            txtEmail.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }
}