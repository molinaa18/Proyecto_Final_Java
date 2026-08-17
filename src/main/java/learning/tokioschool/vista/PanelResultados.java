package learning.tokioschool.vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Panel de interfaz gráfica encargado de presentar el desenlace de la partida.
 * Muestra el informe final del combate y proporciona controles de navegación
 * para reiniciar el ciclo de juego o finalizar la ejecución de la aplicación.
 */
public class PanelResultados extends JPanel {

    private final JTextArea txtResumen;

    public PanelResultados(VentanaPrincipal ventana) {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel lblTitulo = new JLabel("RESOLUCIÓN DE LA BATALLA", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Aniron", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(50, 50, 50));
        add(lblTitulo, BorderLayout.NORTH);

        txtResumen = new JTextArea();
        txtResumen.setEditable(false);
        txtResumen.setFont(new Font("Aniron", Font.BOLD, 14));
        txtResumen.setBackground(new Color(245, 245, 245));
        txtResumen.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(txtResumen);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));

        JButton btnReiniciar = new JButton("Nueva Batalla");
        btnReiniciar.setFont(new Font("Aniron", Font.BOLD, 16));
        btnReiniciar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnReiniciar.addActionListener(e -> ventana.mostrarPantallaPreparacion());

        JButton btnSalir = new JButton("Salir");
        btnSalir.setFont(new Font("Aniron", Font.BOLD, 16));
        btnSalir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSalir.addActionListener(e -> System.exit(0));

        panelSur.add(btnReiniciar);
        panelSur.add(btnSalir);
        add(panelSur, BorderLayout.SOUTH);
    }

    /**
     * Procesa y despliega el registro final de la batalla en el componente de texto,
     * aplicando un formato estructurado y limpiando cualquier dato residual de partidas anteriores.
     *
     * @param mensaje Cadena de texto que contiene el informe detallado de las bajas y supervivientes.
     */
    public void mostrarMensajeFinal(String mensaje) {
        txtResumen.setText("");
        txtResumen.append("=================================================\n");
        txtResumen.append("              Informe de Batalla                 \n");
        txtResumen.append("=================================================\n\n");
        txtResumen.append(mensaje);
        txtResumen.append("\n=================================================\n");
    }
}