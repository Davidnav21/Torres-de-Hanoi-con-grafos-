import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Panel que dibuja los postes y discos, y captura los clics del jugador.
 * No conoce el grafo ni valida movimientos: solo reporta la intención de
 * movimiento del usuario (origen -> destino) a través de OyenteMovimiento,
 * y sabe dibujar cualquier Estado que se le pase con actualizar().
 */
public class PanelTablero extends JPanel {

    /** Callback para notificar que el jugador intentó mover un disco de un poste a otro. */
    public interface OyenteMovimiento {
        void onIntentoMovimiento(int origen, int destino);
    }

    private static final int ANCHO_PEG = 220;

    private Estado estado;
    private int discos;
    private int pegSeleccionado = -1;
    private boolean bloqueado = false;
    private OyenteMovimiento oyente;

    public PanelTablero() {
        setBackground(new Color(245, 245, 250));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                manejarClic(e.getX());
            }
        });
    }

    public void setOyenteMovimiento(OyenteMovimiento oyente) {
        this.oyente = oyente;
    }

    /** Bloquea los clics del usuario (por ejemplo, mientras se anima la solución automática). */
    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    /** Actualiza el estado que se dibuja en pantalla y limpia la selección actual. */
    public void actualizar(Estado nuevoEstado, int numDiscos) {
        this.estado = nuevoEstado;
        this.discos = numDiscos;
        this.pegSeleccionado = -1;
        repaint();
    }

    private void manejarClic(int x) {
        if (bloqueado || estado == null) return;
        int peg = x / ANCHO_PEG;
        if (peg > 2) return;

        if (pegSeleccionado == -1) {
            if (estado.discoSuperior(peg) != -1) {
                pegSeleccionado = peg;
                repaint();
            }
        } else if (peg == pegSeleccionado) {
            pegSeleccionado = -1;
            repaint();
        } else {
            int origen = pegSeleccionado;
            pegSeleccionado = -1;
            repaint();
            if (oyente != null) oyente.onIntentoMovimiento(origen, peg);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (estado == null) return;
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int alto = getHeight();
        int baseY = alto - 60;

        // Postes y bases
        for (int p = 0; p < 3; p++) {
            int cx = p * ANCHO_PEG + ANCHO_PEG / 2;
            g2.setColor(pegSeleccionado == p ? new Color(255, 215, 120) : new Color(205, 205, 210));
            g2.fillRoundRect(p * ANCHO_PEG + 25, baseY, ANCHO_PEG - 50, 16, 8, 8);
            g2.setColor(new Color(120, 90, 60));
            g2.fillRect(cx - 6, baseY - 260, 12, 260);
        }

        // Discos
        int alturaDisco = 24;
        for (int p = 0; p < 3; p++) {
            List<Integer> pilar = estado.discosEnPeg(p);
            int cx = p * ANCHO_PEG + ANCHO_PEG / 2;
            int nivel = 0;
            for (int disco : pilar) { // de más grande (fondo) a más pequeño (arriba)
                int anchoDisco = 32 + disco * 14;
                int y = baseY - alturaDisco * (nivel + 1);
                g2.setColor(colorDisco(disco));
                g2.fillRoundRect(cx - anchoDisco / 2, y, anchoDisco, alturaDisco - 4, 10, 10);
                g2.setColor(new Color(60, 60, 60));
                g2.drawRoundRect(cx - anchoDisco / 2, y, anchoDisco, alturaDisco - 4, 10, 10);
                nivel++;
            }
        }
    }

    private Color colorDisco(int disco) {
        float tono = (discos <= 1) ? 0f : (float) disco / (discos - 1);
        return Color.getHSBColor(tono * 0.75f, 0.6f, 0.92f);
    }
}
