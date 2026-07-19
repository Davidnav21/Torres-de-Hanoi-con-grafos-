import javax.swing.*;

/**
 * Punto de entrada del juego Torres de Hanoi.
 *
 * Este proyecto está modularizado en clases independientes:
 *  - Estado.java        -> vértice del grafo (una configuración del tablero)
 *  - GrafoEstados.java  -> el grafo en sí (aristas = movimientos legales, BFS)
 *  - PanelTablero.java  -> vista: dibuja el tablero y captura los clics
 *  - VentanaHanoi.java  -> controlador: conecta el grafo con la vista
 *  - TorresHanoiGrafo.java (este archivo) -> arranca la aplicación
 */
public class TorresHanoiGrafo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaHanoi ventana = new VentanaHanoi();
            ventana.setVisible(true);
        });
    }
}
