package learning.tokioschool;

import learning.tokioschool.vista.VentanaPrincipal;
import javax.swing.*;
import java.awt.*;
import java.io.InputStream;

/**
 * Clase principal que actúa como punto de entrada de la aplicación.
 * Inicializa las configuraciones globales e inicia la ejecución de la interfaz gráfica.
 */
public class Juego {

    /**
     * Método principal de ejecución.
     * Inicia el hilo de eventos de Swing (EDT) para garantizar la seguridad en la concurrencia
     * de los componentes gráficos y despliega la ventana principal.
     *
     * @param args Argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            configurarFuenteGlobal();
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }

    /**
     * Carga la fuente desde los recursos del sistema y la establece
     * como la predeterminada para todos los componentes de la interfaz a través del UIManager.
     * En caso de no encontrar el recurso o fallar la lectura, el sistema mantiene la fuente estándar.
     */
    public static void configurarFuenteGlobal() {
        try {
            InputStream is = Juego.class.getResourceAsStream("/fonts/Aniron.ttf");
            if (is == null) {
                System.out.println("No se encontró la fuente. Se usará la de por defecto.");
                return;
            }
            Font fuenteCustom = Font.createFont(Font.TRUETYPE_FONT, is);

            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(fuenteCustom);

            Font fuenteBase = fuenteCustom.deriveFont(Font.PLAIN, 14f);
            javax.swing.plaf.FontUIResource fontRes = new javax.swing.plaf.FontUIResource(fuenteBase);

            java.util.Enumeration<Object> keys = UIManager.getDefaults().keys();
            while (keys.hasMoreElements()) {
                Object key = keys.nextElement();
                Object value = UIManager.get(key);
                if (value instanceof javax.swing.plaf.FontUIResource) {
                    UIManager.put(key, fontRes);
                }
            }
        } catch (Exception e) {
            System.err.println("Error al aplicar la fuente global.");
            e.printStackTrace();
        }
    }
}