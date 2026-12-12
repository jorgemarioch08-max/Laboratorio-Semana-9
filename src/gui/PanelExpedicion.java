package gui;

import logica.ZoneList;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class PanelExpedicion extends JPanel {
    public static final int RUTAS = 4;

    private JProgressBar barra;
    private JTextArea[] txtRutas;

    public PanelExpedicion() {
        setLayout(new BorderLayout(5, 5));
        setBackground(VentanaPrincipal.FONDO);
        TitledBorder borde = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE), "EXPEDICIÓN");
        borde.setTitleColor(VentanaPrincipal.TEXTO);
        borde.setTitleFont(new Font("SansSerif", Font.BOLD, 14));
        setBorder(borde);

        barra = new JProgressBar();
        barra.setStringPainted(true);
        barra.setForeground(VentanaPrincipal.BARRA);
        barra.setBackground(VentanaPrincipal.PANEL);
        barra.setBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE));
        add(barra, BorderLayout.NORTH);

        JPanel panelRutas = new JPanel(new GridLayout(1, RUTAS, 8, 0));
        panelRutas.setBackground(VentanaPrincipal.FONDO);
        txtRutas = new JTextArea[RUTAS];
        for (int i = 0; i < RUTAS; i++) {
            txtRutas[i] = new JTextArea();
            txtRutas[i].setEditable(false);
            txtRutas[i].setFont(new Font("Monospaced", Font.PLAIN, 13));
            txtRutas[i].setBackground(VentanaPrincipal.PANEL);
            txtRutas[i].setForeground(VentanaPrincipal.TEXTO);
            JScrollPane scroll = new JScrollPane(txtRutas[i]);
            TitledBorder bordeRuta = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE), "Ruta " + (i+1));
            bordeRuta.setTitleColor(VentanaPrincipal.TEXTO);
            scroll.setBorder(bordeRuta);
            scroll.setBackground(VentanaPrincipal.FONDO);
            panelRutas.add(scroll);
        }
        add(panelRutas, BorderLayout.CENTER);
    }

    public void actualizar(ZoneList zona) {
        int size = zona.size();
        barra.setMaximum(zona.getCapacidad());
        barra.setValue(size);
        barra.setString(size + " / " + zona.getCapacidad() + " paquetes");
        for (int i = 0; i < RUTAS; i++)
            txtRutas[i].setText(zona.listadoRuta(i+1));
    }
}