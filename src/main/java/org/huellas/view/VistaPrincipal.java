package org.huellas.view;

import org.huellas.controller.CitaController;
import org.huellas.model.Cita;
import org.huellas.model.Mascota;


import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;

public class VistaPrincipal extends JFrame {

    private CitaController citaController = new CitaController();

    private JTextField txtNombre = new JTextField(20);
    private JTextField txtEspecie = new JTextField(20);
    private JTextField txtRaza = new JTextField(20);
    private JTextField txtMotivo = new JTextField(20);
    private JTextField txtVetId = new JTextField(20);
    private JButton btnRegistrar = new JButton("Registrar Mascota y Cita");
    private JTextArea txtResultado = new JTextArea(5, 30);

    public VistaPrincipal() {
        setTitle("Clínica Huellas Sanas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Nombre mascota:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Especie:"));
        panel.add(txtEspecie);
        panel.add(new JLabel("Raza:"));
        panel.add(txtRaza);
        panel.add(new JLabel("Motivo cita:"));
        panel.add(txtMotivo);
        panel.add(new JLabel("ID Veterinario:"));
        panel.add(txtVetId);
        panel.add(new JLabel(""));
        panel.add(btnRegistrar);

        btnRegistrar.addActionListener(e -> registrar());

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(txtResultado), BorderLayout.CENTER);

        setVisible(true);
    }

    private void registrar() {
        try {
            Mascota mascota = new Mascota(
                    0,
                    txtNombre.getText(),
                    txtEspecie.getText(),
                    txtRaza.getText(),
                    1
            );

            Cita cita = new Cita(
                    Integer.parseInt(txtVetId.getText()),
                    0,
                    "PENDIENTE",
                    txtMotivo.getText(),
                    LocalDateTime.now(),
                    0
            );

            citaController.registrarMascotaYCita(mascota, cita);
            txtResultado.setText("✅ Mascota y cita registradas exitosamente.");

        } catch (Exception ex) {
            txtResultado.setText("❌ Error: " + ex.getMessage());
        }
    }
}