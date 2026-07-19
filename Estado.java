import java.util.*;

/**
 * Representa un VÉRTICE del grafo de estados: la posición (poste 0, 1 o 2)
 * de cada disco en un momento dado.
 *
 * posiciones[d] = poste en el que se encuentra el disco d.
 * El disco 0 es el más pequeño; el disco (numDiscos-1) es el más grande.
 */
public class Estado {
    final int[] posiciones;

    public Estado(int[] posiciones) {
        this.posiciones = posiciones;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Estado)) return false;
        return Arrays.equals(posiciones, ((Estado) o).posiciones);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(posiciones);
    }

    /** Devuelve un nuevo Estado con el disco indicado movido al poste destino. */
    public Estado moverDisco(int disco, int pegDestino) {
        int[] nuevo = posiciones.clone();
        nuevo[disco] = pegDestino;
        return new Estado(nuevo);
    }

    /** Disco superior de un poste (el de menor índice = más pequeño), o -1 si está vacío. */
    public int discoSuperior(int peg) {
        int menor = Integer.MAX_VALUE;
        for (int d = 0; d < posiciones.length; d++) {
            if (posiciones[d] == peg && d < menor) menor = d;
        }
        return menor == Integer.MAX_VALUE ? -1 : menor;
    }

    /** Discos presentes en un poste, ordenados del más grande (fondo) al más pequeño (arriba). */
    public List<Integer> discosEnPeg(int peg) {
        List<Integer> lista = new ArrayList<>();
        for (int d = 0; d < posiciones.length; d++) {
            if (posiciones[d] == peg) lista.add(d);
        }
        lista.sort(Collections.reverseOrder());
        return lista;
    }
}
