package learning.tokioschool.vista;

import learning.tokioschool.modelo.Bestia;
import learning.tokioschool.modelo.Heroe;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Ventana principal de la aplicación que actúa como contenedor maestro.
 * Gestiona la inicialización de la interfaz y la transición entre las diferentes vistas
 * del juego mediante un gestor de diseño de tarjetas (CardLayout).
 */
public class VentanaPrincipal extends JFrame {

    private final CardLayout cardLayout;
    private final JPanel contenedorPrincipal;

    private final PanelPreparacion panelPreparacion;
    private final PanelBatalla panelBatalla;
    private final PanelResultados panelResultados;

    public VentanaPrincipal() {
        setTitle("La Batalla por la Tierra Media");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        contenedorPrincipal = new JPanel(cardLayout);

        panelPreparacion = new PanelPreparacion(this);
        panelBatalla = new PanelBatalla(this);
        panelResultados = new PanelResultados(this);

        contenedorPrincipal.add(panelPreparacion, "PREPARACION");
        contenedorPrincipal.add(panelBatalla, "BATALLA");
        contenedorPrincipal.add(panelResultados, "RESULTADOS");

        add(contenedorPrincipal);
        cardLayout.show(contenedorPrincipal, "PREPARACION");
    }

    /**
     * Restaura los datos del panel de preparación y establece su vista como activa.
     */
    public void mostrarPantallaPreparacion() {
        panelPreparacion.resetearPantalla();
        cardLayout.show(contenedorPrincipal, "PREPARACION");
    }

    /**
     * Configura el panel de batalla con los ejércitos suministrados y transita a la vista de combate.
     *
     * @param heroes Lista de héroes que formarán el ejército.
     * @param bestias Lista de bestias que formarán el ejército.
     */
    public void iniciarBatalla(ArrayList<Heroe> heroes, ArrayList<Bestia> bestias) {
        panelBatalla.inicializarPartida(heroes, bestias);
        cardLayout.show(contenedorPrincipal, "BATALLA");
    }

    /**
     * Actualiza el panel de resultados con el registro final de la partida y transita a su vista.
     *
     * @param mensajeFinal Cadena de texto con el informe detallado de la resolución del combate.
     */
    public void mostrarPantallaResultados(String mensajeFinal) {
        panelResultados.mostrarMensajeFinal(mensajeFinal);
        cardLayout.show(contenedorPrincipal, "RESULTADOS");
    }
}