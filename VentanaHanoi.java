import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * Ventana principal: arma la interfaz gráfica (Swing), mantiene el estado
 * actual del juego y actúa como intermediaria entre el GrafoEstados
 * (lógica/datos) y el PanelTablero (dibujo/entrada del usuario).
 */
public class VentanaHanoi extends JFrame {
    private int numDiscos = 4;
    private GrafoEstados grafo;
    private Estado estadoActual;
    private Estado estadoMeta;
    private PanelTablero panel;
    private JLabel etiquetaMovimientos;
    private JLabel etiquetaOptimo;
    private int contadorMovimientos = 0;
    private JSpinner selectorDiscos;
    private Timer timerAnimacion;
    private JButton botonReiniciar;
    private JButton botonResolver;

    public VentanaHanoi() {
        super("Torres de Hanoi \u2014 Grafo de Estados");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelSuperior.add(new JLabel("Número de discos:"));
        selectorDiscos = new JSpinner(new SpinnerNumberModel(numDiscos, 3, 10, 1));
        panelSuperior.add(selectorDiscos);

        botonReiniciar = new JButton("Reiniciar");
        botonResolver = new JButton("Resolver automáticamente");
        panelSuperior.add(botonReiniciar);
        panelSuperior.add(botonResolver);

        etiquetaMovimientos = new JLabel("Movimientos: 0");
        etiquetaOptimo = new JLabel("");
        panelSuperior.add(Box.createHorizontalStrut(20));
        panelSuperior.add(etiquetaMovimientos);
        panelSuperior.add(Box.createHorizontalStrut(10));
        panelSuperior.add(etiquetaOptimo);

        add(panelSuperior, BorderLayout.NORTH);

        panel = new PanelTablero();
        panel.setOyenteMovimiento(this::intentarMover);
        add(panel, BorderLayout.CENTER);

        JLabel ayuda = new JLabel(
            "  Haz clic en un poste para elegir el disco de origen y luego en otro poste para moverlo.",
            SwingConstants.CENTER);
        add(ayuda, BorderLayout.SOUTH);

        botonReiniciar.addActionListener(e -> reiniciar());
        botonResolver.addActionListener(e -> resolverAutomaticamente());

        reiniciar();

        setSize(820, 620);
        setLocationRelativeTo(null);
    }

    private void reiniciar() {
        if (timerAnimacion != null && timerAnimacion.isRunning()) timerAnimacion.stop();
        numDiscos = (Integer) selectorDiscos.getValue();
        int[] inicial = new int[numDiscos]; // todos los discos empiezan en el poste 0
        int[] meta = new int[numDiscos];
        Arrays.fill(meta, 2); // el objetivo es moverlos todos al poste 2
        estadoActual = new Estado(inicial);
        estadoMeta = new Estado(meta);
        grafo = new GrafoEstados(numDiscos);
        contadorMovimientos = 0;
        etiquetaMovimientos.setText("Movimientos: 0");
        etiquetaOptimo.setText("Óptimo: " + ((1 << numDiscos) - 1));
        botonReiniciar.setEnabled(true);
        botonResolver.setEnabled(true);
        panel.setBloqueado(false);
        panel.actualizar(estadoActual, numDiscos);
    }

    /** Se invoca cuando el jugador hace clic en un poste de origen y luego en uno de destino. */
    private void intentarMover(int origen, int destino) {
        int discoSup = estadoActual.discoSuperior(origen);
        if (discoSup == -1) return;
        Estado propuesto = estadoActual.moverDisco(discoSup, destino);

        // Validamos el movimiento consultando si existe una ARISTA en el grafo
        // entre el estado actual y el estado propuesto.
        if (grafo.sonVecinos(estadoActual, propuesto)) {
            estadoActual = propuesto;
            contadorMovimientos++;
            etiquetaMovimientos.setText("Movimientos: " + contadorMovimientos);
            panel.actualizar(estadoActual, numDiscos);
            if (estadoActual.equals(estadoMeta)) {
                JOptionPane.showMessageDialog(this,
                    "¡Felicidades! Resuelto en " + contadorMovimientos + " movimientos.\n" +
                    "(Óptimo: " + ((1 << numDiscos) - 1) + ")");
            }
        } else {
            Toolkit.getDefaultToolkit().beep();
        }
    }

    private void resolverAutomaticamente() {
        botonReiniciar.setEnabled(false);
        botonResolver.setEnabled(false);
        panel.setBloqueado(true);

        grafo.construirGrafoCompleto(estadoActual);
        List<Estado> camino = grafo.caminoMasCorto(estadoActual, estadoMeta);
        if (camino.isEmpty()) {
            botonReiniciar.setEnabled(true);
            botonResolver.setEnabled(true);
            panel.setBloqueado(false);
            return;
        }

        Iterator<Estado> it = camino.iterator();
        it.next(); // el primer elemento es el estado actual, lo saltamos

        timerAnimacion = new Timer(500, null);
        timerAnimacion.addActionListener(e -> {
            if (!it.hasNext()) {
                timerAnimacion.stop();
                botonReiniciar.setEnabled(true);
                botonResolver.setEnabled(true);
                panel.setBloqueado(false);
                return;
            }
            estadoActual = it.next();
            contadorMovimientos++;
            etiquetaMovimientos.setText("Movimientos: " + contadorMovimientos);
            panel.actualizar(estadoActual, numDiscos);
            if (estadoActual.equals(estadoMeta)) {
                timerAnimacion.stop();
                botonReiniciar.setEnabled(true);
                botonResolver.setEnabled(true);
                panel.setBloqueado(false);
                JOptionPane.showMessageDialog(this,
                    "¡Resuelto en " + contadorMovimientos + " movimientos!");
            }
        });
        timerAnimacion.start();
    }
}
