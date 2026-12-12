package gui;

import logica.ZoneList;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class PanelZona extends JPanel {
    private JProgressBar barra;
    private JTextArea txtPaquetes;

    public PanelZona(String titulo) {
        setLayout(new BorderLayout(5, 5));
        setBackground(VentanaPrincipal.FONDO);
        TitledBorder borde = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE), titulo);
        borde.setTitleColor(VentanaPrincipal.TEXTO);
        borde.setTitleFont(new Font("SansSerif", Font.BOLD, 14));
        setBorder(borde);

        barra = new JProgressBar();
        barra.setStringPainted(true);
        barra.setForeground(VentanaPrincipal.BARRA);
        barra.setBackground(VentanaPrincipal.PANEL);
        barra.setBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE));

        txtPaquetes = new JTextArea();
        txtPaquetes.setEditable(false);
        txtPaquetes.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtPaquetes.setBackground(VentanaPrincipal.PANEL);
        txtPaquetes.setForeground(VentanaPrincipal.TEXTO);
        JScrollPane scroll = new JScrollPane(txtPaquetes);
        scroll.setBorder(BorderFactory.createLineBorder(VentanaPrincipal.BORDE));

        add(barra, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    public void actualizar(ZoneList zona) {
        int size = zona.size();
        barra.setMaximum(zona.getCapacidad());
        barra.setValue(size);
        barra.setString(size + " / " + zona.getCapacidad() + " paquetes");
        txtPaquetes.setText(zona.listado());
    }

    public void actualizar(ZoneList zona, String trabajando) {
        actualizar(zona);
        txtPaquetes.setText(trabajando + "\n" + zona.listado());
    }
}
