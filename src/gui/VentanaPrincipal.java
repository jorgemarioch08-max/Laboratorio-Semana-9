package gui;

import logica.ClassifierThread;
import logica.LogListener;
import logica.LogisticaManager;
import logica.PackagerThread;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame implements ActionListener, LogListener {
    public static final Color FONDO = new Color(0x333333);
    public static final Color PANEL = new Color(0x444444);
    public static final Color BORDE = new Color(0x555555);
    public static final Color BOTON = new Color(0xE0E0E0);
    public static final Color BARRA = new Color(0xBDBDBD);
    public static final Color TEXTO = Color.WHITE;

    private LogisticaManager manager;
    private JButton btnIniciar, btnPausar, btnReanudar, btnDetener, btnReiniciar, btnEstadisticas;
    private PanelZona panelRecepcion, panelAlmacen, panelClasificacion, panelEmpaquetado;
    private PanelExpedicion panelExpedicion;
    private PanelReparto panelReparto;
    private JTextArea txtLog;
    private Timer timer;

    public VentanaPrincipal() {
        manager = new LogisticaManager(this);

        setTitle("Sistema de Paquetería");
        setSize(1300, 1000);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(FONDO);

        JLabel lblTitulo = new JLabel("SISTEMA DE PAQUETERÍA", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitulo.setForeground(TEXTO);
        btnIniciar = crearBoton("INICIAR");
        btnPausar = crearBoton("PAUSAR");
        btnReanudar = crearBoton("REANUDAR");
        btnDetener = crearBoton("DETENER");
        btnReiniciar = crearBoton("REINICIAR");
        btnEstadisticas = crearBoton("ESTADÍSTICAS");
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panelBotones.setBackground(FONDO);
        panelBotones.add(btnIniciar);
        panelBotones.add(btnPausar);
        panelBotones.add(btnReanudar);
        panelBotones.add(btnDetener);
        panelBotones.add(btnReiniciar);
        panelBotones.add(btnEstadisticas);
        JPanel panelArriba = new JPanel(new BorderLayout());
        panelArriba.setBackground(FONDO);
        panelArriba.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        panelArriba.add(lblTitulo, BorderLayout.NORTH);
        panelArriba.add(panelBotones, BorderLayout.CENTER);
        add(panelArriba, BorderLayout.NORTH);

        panelRecepcion = new PanelZona("RECEPCIÓN");
        panelAlmacen = new PanelZona("ALMACÉN");
        panelClasificacion = new PanelZona("CLASIFICACIÓN");
        JPanel panelZonas = new JPanel(new GridLayout(1, 0, 10, 10));
        panelZonas.setBackground(FONDO);
        panelZonas.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        panelZonas.add(panelRecepcion);
        panelZonas.add(panelAlmacen);
        panelZonas.add(panelClasificacion);
        panelEmpaquetado = new PanelZona("EMPAQUETADO");
        panelEmpaquetado.setPreferredSize(new Dimension(400, 0));
        panelExpedicion = new PanelExpedicion();
        JPanel panelFila2 = new JPanel(new BorderLayout(10, 0));
        panelFila2.setBackground(FONDO);
        panelFila2.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        panelFila2.add(panelEmpaquetado, BorderLayout.WEST);
        panelFila2.add(panelExpedicion, BorderLayout.CENTER);

        panelReparto = new PanelReparto();
        JPanel panelFila3 = new JPanel(new BorderLayout());
        panelFila3.setBackground(FONDO);
        panelFila3.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        panelFila3.add(panelReparto, BorderLayout.CENTER);

        JPanel panelCentro = new JPanel(new GridLayout(3, 1, 0, 10));
        panelCentro.setBackground(FONDO);
        panelCentro.add(panelZonas);
        panelCentro.add(panelFila2);
        panelCentro.add(panelFila3);
        add(panelCentro, BorderLayout.CENTER);

        txtLog = new JTextArea(8, 0);
        txtLog.setEditable(false);
        txtLog.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtLog.setBackground(PANEL);
        txtLog.setForeground(TEXTO);
        JScrollPane scrollLog = new JScrollPane(txtLog);
        TitledBorder bordeLog = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(BORDE), "REGISTRO DEL SISTEMA");
        bordeLog.setTitleColor(TEXTO);
        bordeLog.setTitleFont(new Font("SansSerif", Font.BOLD, 14));
        scrollLog.setBorder(bordeLog);
        scrollLog.setBackground(FONDO);
        JPanel panelAbajo = new JPanel(new BorderLayout());
        panelAbajo.setBackground(FONDO);
        panelAbajo.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        panelAbajo.add(scrollLog, BorderLayout.CENTER);
        add(panelAbajo, BorderLayout.SOUTH);

        actualizarBotones(false, false);
        refrescar();

        timer = new Timer(300, this);
        timer.start();
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 14));
        boton.setBackground(BOTON);
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.addActionListener(this);
        return boton;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();
        if (origen == timer) {
            refrescar();
        } else if (origen == btnIniciar) {
            manager.iniciar();
            actualizarBotones(true, false);
        } else if (origen == btnPausar) {
            manager.pausar();
            actualizarBotones(true, true);
        } else if (origen == btnReanudar) {
            manager.reanudar();
            actualizarBotones(true, false);
        } else if (origen == btnDetener) {
            manager.detener();
            actualizarBotones(false, false);
        } else if (origen == btnReiniciar) {
            txtLog.setText("");
            manager.reiniciar();
            actualizarBotones(true, false);
        } else if (origen == btnEstadisticas) {
            mostrarEstadisticas();
        }
    }

    private void mostrarEstadisticas() {
        JTextArea txt = new JTextArea(manager.getStats().reporte(manager));
        txt.setEditable(false);
        txt.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txt.setBackground(PANEL);
        txt.setForeground(TEXTO);
        txt.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JOptionPane.showMessageDialog(this, txt, "Estadísticas", JOptionPane.PLAIN_MESSAGE);
    }

    private void actualizarBotones(boolean corriendo, boolean pausado) {
        btnIniciar.setEnabled(!corriendo);
        btnPausar.setEnabled(corriendo && !pausado);
        btnReanudar.setEnabled(corriendo && pausado);
        btnDetener.setEnabled(corriendo);
    }

    private void refrescar() {
        panelRecepcion.actualizar(manager.getReceptionList());
        panelAlmacen.actualizar(manager.getStoredList());
        panelClasificacion.actualizar(manager.getClassificationList(), clasificando());
        panelEmpaquetado.actualizar(manager.getPackagingList(), empaquetando());
        panelExpedicion.actualizar(manager.getDispatchList());
        panelReparto.actualizar(manager);
    }

    private String clasificando() {
        String txt = "";
        ClassifierThread[] clasificadores = manager.getClasificadores();
        for (int i = 0; i < LogisticaManager.CLASIFICADORES; i++) {
            String actual = "libre";
            if (clasificadores != null && clasificadores[i].getActual() != null)
                actual = clasificadores[i].getActual().toString();
            txt+="Clasificador " + (i+1) + " → " + actual + "\n";
        }
        return txt;
    }

    private String empaquetando() {
        String txt = "";
        PackagerThread[] empaquetadores = manager.getEmpaquetadores();
        for (int i = 0; i < LogisticaManager.EMPAQUETADORES; i++) {
            String actual = "libre";
            if (empaquetadores != null && empaquetadores[i].getCurrent() != null)
                actual = empaquetadores[i].getCurrent() + " (" + empaquetadores[i].getCurrent().getWeight() + " kg)";
            txt+="Empaquetador " + (i+1) + " → " + actual + "\n";
        }
        return txt;
    }

    @Override
    public void registrar(final String mensaje) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                txtLog.append(mensaje + "\n");
                txtLog.setCaretPosition(txtLog.getDocument().getLength());
            }
        });
    }
}
