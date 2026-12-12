package gui;

import logica.DeliveryThread;
import logica.LogisticaManager;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class PanelReparto extends JPanel {
    private JLabel[] lblEstado;
    private JLabel[] lblEntregados;
    private JProgressBar[] barras;
    private JLabel lblTotales;

    public PanelReparto() {
        setLayout(new BorderLayout(5, 5));
        setBackground(VentanaPrincipal.FONDO);
        TitledBorder borde = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE), "REPARTO");
        borde.setTitleColor(VentanaPrincipal.TEXTO);
        borde.setTitleFont(new Font("SansSerif", Font.BOLD, 14));
        setBorder(borde);

        int total = LogisticaManager.CAPACIDADES.length;
        JPanel panelRepartidores = new JPanel(new GridLayout(1, total, 10, 0));
        panelRepartidores.setBackground(VentanaPrincipal.FONDO);
        lblEstado = new JLabel[total];
        lblEntregados = new JLabel[total];
        barras = new JProgressBar[total];
        for (int i = 0; i < total; i++) {
            JPanel tarjeta = new JPanel(new GridLayout(3, 1, 0, 4));
            tarjeta.setBackground(VentanaPrincipal.PANEL);
            TitledBorder bordeTarjeta = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE),
                    "Repartidor " + (i+1) + " - Ruta " + (i+1));
            bordeTarjeta.setTitleColor(VentanaPrincipal.TEXTO);
            tarjeta.setBorder(bordeTarjeta);

            lblEstado[i] = crearLabel();
            barras[i] = new JProgressBar(0, LogisticaManager.CAPACIDADES[i]);
            barras[i].setStringPainted(true);
            barras[i].setForeground(VentanaPrincipal.BARRA);
            barras[i].setBackground(VentanaPrincipal.FONDO);
            lblEntregados[i] = crearLabel();
            tarjeta.add(lblEstado[i]);
            tarjeta.add(barras[i]);
            tarjeta.add(lblEntregados[i]);
            panelRepartidores.add(tarjeta);
        }
        add(panelRepartidores, BorderLayout.CENTER);

        lblTotales = crearLabel();
        lblTotales.setFont(new Font("SansSerif", Font.BOLD, 14));
        add(lblTotales, BorderLayout.SOUTH);
    }

    private JLabel crearLabel() {
        JLabel lbl = new JLabel();
        lbl.setForeground(VentanaPrincipal.TEXTO);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return lbl;
    }

    public void actualizar(LogisticaManager manager) {
        DeliveryThread[] repartidores = manager.getRepartidores();
        for (int i = 0; i < barras.length; i++) {
            int capacidad = LogisticaManager.CAPACIDADES[i];
            int carga = 0;
            int entregados = 0;
            String estado = "DISPONIBLE";
            if (repartidores != null) {
                carga = repartidores[i].getCarga();
                entregados = repartidores[i].getEntregados();
                estado = repartidores[i].getStatus().toString();
            }
            lblEstado[i].setText("  Estado: " + estado);
            barras[i].setValue(carga);
            barras[i].setString(carga + "/" + capacidad + (carga == capacidad ? "  [ LLENO ]" : ""));
            lblEntregados[i].setText("  Entregados: " + entregados);
        }
        lblTotales.setText("Entregados: " + manager.getDeliveredList().size() + "     Devueltos: " + manager.getReturnedList().size());
    }
}
