package learning.tokioschool.vista;

import learning.tokioschool.modelo.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel de interfaz gráfica destinado a la configuración previa al combate.
 * Permite al usuario crear, organizar y gestionar los ejércitos de ambas facciones
 * antes de iniciar la simulación de la batalla.
 */
public class PanelPreparacion extends JPanel {

    private final VentanaPrincipal ventana;

    private final DefaultListModel<Heroe> modeloHeroes;
    private final JList<Heroe> jlistHeroes;

    private final DefaultListModel<Bestia> modeloBestias;
    private final JList<Bestia> jlistBestias;

    public PanelPreparacion(VentanaPrincipal ventana) {
        this.ventana = ventana;
        setLayout(new BorderLayout(10, 10));

        modeloHeroes = new DefaultListModel<>();
        jlistHeroes = new JList<>(modeloHeroes);

        modeloBestias = new DefaultListModel<>();
        jlistBestias = new JList<>(modeloBestias);

        JPanel panelFacciones = new JPanel(new GridLayout(1, 2, 15, 0));
        panelFacciones.add(crearPanelFaccion("Héroes", true));
        panelFacciones.add(crearPanelFaccion("Bestias", false));
        panelFacciones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(panelFacciones, BorderLayout.CENTER);

        JButton btnLucha = new JButton("Iniciar la Batalla");
        btnLucha.setFont(new Font("Aniron", Font.BOLD, 20));
        btnLucha.addActionListener(e -> prepararEIniciarBatalla());

        JPanel panelInferior = new JPanel();
        panelInferior.add(btnLucha);

        add(panelInferior, BorderLayout.SOUTH);

        configurarClicFondoDeseleccionar(this);
    }

    /**
     * Construye el panel de gestión para una facción específica, integrando el
     * formulario de creación, la vista de lista y los controles de edición.
     *
     * @param titulo El encabezado del borde del panel.
     * @param esHeroe Determina el conjunto de clases y validaciones aplicables (true para Héroes, false para Bestias).
     * @return El contenedor JPanel completamente ensamblado.
     */
    private JPanel crearPanelFaccion(String titulo, boolean esHeroe) {
        JPanel panelMain = new JPanel(new BorderLayout(5, 5));
        panelMain.setBorder(BorderFactory.createTitledBorder(titulo));

        // Formulario de creación
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        JTextField txtNombre = new JTextField();
        JComboBox<String> cbTipo = new JComboBox<>(esHeroe ?
                new String[]{"Elfo", "Humano", "Hobbit"} :
                new String[]{"Orco", "Trasgo"});
        JTextField txtVida = new JTextField();
        JTextField txtArmadura = new JTextField();

        form.add(new JLabel("Nombre:")); form.add(txtNombre);
        form.add(new JLabel("Tipo:")); form.add(cbTipo);
        form.add(new JLabel("Vida:")); form.add(txtVida);
        form.add(new JLabel("Armadura:")); form.add(txtArmadura);

        JButton btnAnadir = new JButton(esHeroe ? "Añadir héroe" : "Añadir bestia");

        btnAnadir.addActionListener(e -> {
            try {
                String nombre = txtNombre.getText();
                int vida = Integer.parseInt(txtVida.getText());
                int armadura = Integer.parseInt(txtArmadura.getText());
                String tipo = (String) cbTipo.getSelectedItem();

                if (armadura < 0 || armadura > 90) {
                    JOptionPane.showMessageDialog(this,
                            "Valor máximo de armadura = 90",
                            "Valor no válido",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (esHeroe) {
                    Heroe h = null;
                    if ("Elfo".equals(tipo)) h = new Elfo(nombre, vida, armadura);
                    else if ("Humano".equals(tipo)) h = new Humano(nombre, vida, armadura);
                    else if ("Hobbit".equals(tipo)) h = new Hobbit(nombre, vida, armadura);
                    if (h != null) modeloHeroes.addElement(h);
                } else {
                    Bestia b = null;
                    if ("Orco".equals(tipo)) b = new Orco(nombre, vida, armadura);
                    else if ("Trasgo".equals(tipo)) b = new Trasgo(nombre, vida, armadura);
                    if (b != null) modeloBestias.addElement(b);
                }

                txtNombre.setText("");
                txtVida.setText("");
                txtArmadura.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Vida y Armadura deben ser números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton btnPredeterminados = new JButton("Cargar Predeterminados");
        btnPredeterminados.addActionListener(e -> {
            if (esHeroe) {
                modeloHeroes.clear();
                modeloHeroes.addElement(new Humano("Aragorn", 160, 35));
                modeloHeroes.addElement(new Elfo("Legolas", 130, 30));
                modeloHeroes.addElement(new Hobbit("Frodo", 90, 25));
                modeloHeroes.addElement(new Hobbit("Sam", 100, 15));
                modeloHeroes.addElement(new Humano("Boromir", 140, 25));
            } else {
                modeloBestias.clear();
                modeloBestias.addElement(new Orco("Lurtz", 170, 30));
                modeloBestias.addElement(new Orco("Uglúk", 150, 30));
                modeloBestias.addElement(new Trasgo("Snaga", 125, 20));
                modeloBestias.addElement(new Orco("Grishnakh", 145, 30));
                modeloBestias.addElement(new Trasgo("Mizzix", 120, 30));
                modeloBestias.addElement(new Trasgo("Dazzaz", 100, 25));
                modeloBestias.addElement(new Trasgo("Grushnow", 90, 30));
            }
        });

        JPanel panelBotonesForm = new JPanel(new GridLayout(2, 1, 2, 2));
        panelBotonesForm.add(btnAnadir);
        panelBotonesForm.add(btnPredeterminados);

        JPanel panelFormTop = new JPanel(new BorderLayout());
        panelFormTop.add(form, BorderLayout.CENTER);
        panelFormTop.add(panelBotonesForm, BorderLayout.SOUTH);

        JScrollPane scrollLista = new JScrollPane(esHeroe ? jlistHeroes : jlistBestias);

        // Controles de lista
        JPanel panelControles = new JPanel(new FlowLayout());
        JButton btnSubir = new JButton("Subir");
        JButton btnBajar = new JButton("Bajar");
        JButton btnEliminar = new JButton("Eliminar");

        configurarBotonesLista(esHeroe, btnSubir, btnBajar, btnEliminar);

        panelControles.add(btnSubir);
        panelControles.add(btnBajar);
        panelControles.add(btnEliminar);

        panelMain.add(panelFormTop, BorderLayout.NORTH);
        panelMain.add(scrollLista, BorderLayout.CENTER);
        panelMain.add(panelControles, BorderLayout.SOUTH);

        return panelMain;
    }

    /**
     * Asigna los manejadores de eventos para la reordenación y eliminación
     * de entidades dentro del modelo de datos de la lista activa.
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    private void configurarBotonesLista(boolean esHeroe, JButton btnSubir, JButton btnBajar, JButton btnEliminar) {
        JList lista = esHeroe ? jlistHeroes : jlistBestias;
        DefaultListModel modelo = esHeroe ? modeloHeroes : modeloBestias;

        btnEliminar.addActionListener(e -> {
            int index = lista.getSelectedIndex();
            if (index != -1) modelo.remove(index);
        });

        btnSubir.addActionListener(e -> {
            int index = lista.getSelectedIndex();
            if (index > 0) {
                Object item = modelo.remove(index);
                modelo.add(index - 1, item);
                lista.setSelectedIndex(index - 1);
            }
        });

        btnBajar.addActionListener(e -> {
            int index = lista.getSelectedIndex();
            if (index >= 0 && index < modelo.getSize() - 1) {
                Object item = modelo.remove(index);
                modelo.add(index + 1, item);
                lista.setSelectedIndex(index + 1);
            }
        });
    }

    /**
     * Valida la existencia mínima de combatientes, extrae las entidades de los modelos
     * visuales y notifica al contenedor principal para iniciar la fase de combate.
     */
    private void prepararEIniciarBatalla() {
        if (modeloHeroes.isEmpty() || modeloBestias.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe haber al menos un personaje en cada bando.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ArrayList<Heroe> ejercitoHeroes = new ArrayList<>();
        for (int i = 0; i < modeloHeroes.getSize(); i++) {
            ejercitoHeroes.add(modeloHeroes.getElementAt(i));
        }

        ArrayList<Bestia> ejercitoBestias = new ArrayList<>();
        for (int i = 0; i < modeloBestias.getSize(); i++) {
            ejercitoBestias.add(modeloBestias.getElementAt(i));
        }

        ventana.iniciarBatalla(ejercitoHeroes, ejercitoBestias);
    }

    /**
     * Implementa un listener recursivo sobre los componentes de la interfaz que
     * anula las selecciones activas en las listas al registrar un clic en áreas no interactivas.
     *
     * @param contenedor El componente raíz sobre el que se aplica la recursividad.
     */
    private void configurarClicFondoDeseleccionar(Container contenedor) {
        contenedor.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                jlistHeroes.clearSelection();
                jlistBestias.clearSelection();
                contenedor.requestFocusInWindow();
            }
        });

        for (Component c : contenedor.getComponents()) {
            if (c instanceof JPanel) {
                configurarClicFondoDeseleccionar((Container) c);
            }
        }
    }

    /**
     * Limpia los modelos de datos de ambos ejércitos, devolviendo las listas
     * a su estado inicial vacío.
     */
    public void resetearPantalla() {
        modeloHeroes.clear();
        modeloBestias.clear();
    }
}