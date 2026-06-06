package GUI;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class MenuPrincipalGUI extends JFrame {

    private JButton btnAltaSocio;
    private JButton btnListadoSocios;

    private JButton btnAltaActividad;
    private JButton btnListadoActividades;

    private JButton btnAltaReserva;
    private JButton btnListadoReservas;

    private JButton btnSalir;

    public MenuPrincipalGUI() {

        setTitle("GymManager");

        setSize(400, 600);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        setLayout(null);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel titulo =
                new JLabel("MENÚ PRINCIPAL");

        titulo.setBounds(120, 30, 200, 30);

        add(titulo);

        // BOTÓN ALTA SOCIO

        btnAltaSocio =
                new JButton("Alta Socio");

        btnAltaSocio.setBounds(100, 80, 180, 40);

        add(btnAltaSocio);

        // BOTÓN LISTADO SOCIOS

        btnListadoSocios =
                new JButton("Listado Socios");

        btnListadoSocios.setBounds(100, 140, 180, 40);

        add(btnListadoSocios);

        // BOTÓN ALTA ACTIVIDAD

        btnAltaActividad =
                new JButton("Alta Actividad");

        btnAltaActividad.setBounds(100, 200, 180, 40);

        add(btnAltaActividad);

        // BOTÓN LISTADO ACTIVIDADES

        btnListadoActividades =
                new JButton("Listado Actividades");

        btnListadoActividades.setBounds(100, 260, 180, 40);

        add(btnListadoActividades);

        // BOTÓN ALTA RESERVA

        btnAltaReserva =
                new JButton("Alta Reserva");

        btnAltaReserva.setBounds(100, 320, 180, 40);

        add(btnAltaReserva);

        // BOTÓN LISTADO RESERVAS

        btnListadoReservas =
                new JButton("Listado Reservas");

        btnListadoReservas.setBounds(100, 380, 180, 40);

        add(btnListadoReservas);

        // BOTÓN SALIR

        btnSalir =
                new JButton("Salir");

        btnSalir.setBounds(100, 440, 180, 40);

        add(btnSalir);

        // EVENTO ALTA SOCIO

        btnAltaSocio.addActionListener(e -> {

            SocioAltaGUI ventana =
                    new SocioAltaGUI();

            ventana.setVisible(true);
        });

        // EVENTO LISTADO SOCIOS

        btnListadoSocios.addActionListener(e -> {

            SocioListadoGUI ventana =
                    new SocioListadoGUI();

            ventana.setVisible(true);
        });

        // EVENTO ALTA ACTIVIDAD

        btnAltaActividad.addActionListener(e -> {

            ActividadAltaGUI ventana =
                    new ActividadAltaGUI();

            ventana.setVisible(true);
        });

        // EVENTO LISTADO ACTIVIDADES

        btnListadoActividades.addActionListener(e -> {

            ActividadListadoGUI ventana =
                    new ActividadListadoGUI();

            ventana.setVisible(true);
        });

        // EVENTO ALTA RESERVA

        btnAltaReserva.addActionListener(e -> {

            ReservaAltaGUI ventana =
                    new ReservaAltaGUI();

            ventana.setVisible(true);
        });

        // EVENTO LISTADO RESERVAS

        btnListadoReservas.addActionListener(e -> {

            ReservaListadoGUI ventana =
                    new ReservaListadoGUI();

            ventana.setVisible(true);
        });

        // EVENTO SALIR

        btnSalir.addActionListener(e -> {

            System.exit(0);
        });
    }
}