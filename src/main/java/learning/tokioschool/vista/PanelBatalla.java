package learning.tokioschool.vista;

import learning.tokioschool.controlador.MotorBatalla;
import learning.tokioschool.modelo.Bestia;
import learning.tokioschool.modelo.Heroe;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel de interfaz gráfica responsable de visualizar el transcurso de la batalla.
 * Muestra el registro de eventos de combate en tiempo real y controla el
 * avance secuencial de los turnos mediante la interacción del usuario.
 */
public class PanelBatalla extends JPanel {

    private final VentanaPrincipal ventana;
    private MotorBatalla motorBatalla;
    private final JTextArea txtLog;
    private final JButton btnSiguienteTurno;

    public PanelBatalla(VentanaPrincipal ventana) {
        this.ventana = ventana;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel("¡ Batalla en Curso !", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Aniron", Font.BOLD, 18));
        add(lblTitulo, BorderLayout.NORTH);

        txtLog = new JTextArea();
        txtLog.setEditable(false);
        txtLog.setFont(new Font("Aniron", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(txtLog);
        add(scrollPane, BorderLayout.CENTER);

        btnSiguienteTurno = new JButton("Pasar Turno");
        btnSiguienteTurno.setFont(new Font("Aniron", Font.BOLD, 14));

        JPanel panelSur = new JPanel();
        panelSur.add(btnSiguienteTurno);
        add(panelSur, BorderLayout.SOUTH);

        btnSiguienteTurno.addActionListener(e -> ejecutarSiguienteTurno());
    }

    /**
     * Prepara el entorno de combate instanciando un nuevo controlador de batalla
     * con los ejércitos proporcionados y reinicia la interfaz gráfica para un nuevo enfrentamiento.
     *
     * @param heroes Lista de entidades de la facción Héroes.
     * @param bestias Lista de entidades de la facción Bestias.
     */
    public void inicializarPartida(ArrayList<Heroe> heroes, ArrayList<Bestia> bestias) {
        this.motorBatalla = new MotorBatalla(heroes, bestias);

        txtLog.setText("¡Comienza la batalla por la Tierra Media!\n\n");
        btnSiguienteTurno.setEnabled(true);
        btnSiguienteTurno.setText("Pasar Turno");
    }

    /**
     * Solicita al controlador el cálculo de un nuevo turno, actualizando el registro
     * visual con los resultados. Si el combate ha concluido, modifica el estado de la
     * interfaz para permitir la transición a la pantalla de resultados.
     */
    private void ejecutarSiguienteTurno() {
        if (motorBatalla != null && !motorBatalla.isJuegoTerminado()) {
            String resultadoTurno = motorBatalla.ejecutarUnTurno();
            txtLog.append(resultadoTurno);
            txtLog.setCaretPosition(txtLog.getDocument().getLength());

            if (motorBatalla.isJuegoTerminado()) {
                btnSiguienteTurno.setText("Ver Resultados");
            }
        } else {
            String mensajeFinal = (motorBatalla != null) ? motorBatalla.getMensajeVictoria() : "Batalla finalizada.";
            ventana.mostrarPantallaResultados(mensajeFinal);
        }
    }
}