import java.util.*;

/**
 * El GRAFO de estados. Los vértices son objetos Estado y las aristas son
 * movimientos legales de un disco entre dos postes. Se construye y se
 * consulta bajo demanda (lazy), y se puede recorrer con BFS para encontrar
 * caminos más cortos (es decir, la solución óptima del rompecabezas).
 */
public class GrafoEstados {
    final int numDiscos;
    /** Lista de adyacencia: cada estado -> lista de estados vecinos alcanzables con un movimiento. */
    final Map<Estado, List<Estado>> adyacencia = new HashMap<>();

    public GrafoEstados(int numDiscos) {
        this.numDiscos = numDiscos;
    }

    /** Genera (o recupera de la caché) los vecinos de un vértice, es decir, todos los movimientos legales. */
    public List<Estado> vecinos(Estado e) {
        List<Estado> existentes = adyacencia.get(e);
        if (existentes != null) return existentes;

        List<Estado> resultado = new ArrayList<>();
        for (int origen = 0; origen < 3; origen++) {
            int discoSup = e.discoSuperior(origen);
            if (discoSup == -1) continue; // poste vacío, no hay nada que mover
            for (int destino = 0; destino < 3; destino++) {
                if (destino == origen) continue;
                int discoDestinoSup = e.discoSuperior(destino);
                if (discoDestinoSup == -1 || discoDestinoSup > discoSup) {
                    resultado.add(e.moverDisco(discoSup, destino));
                }
            }
        }
        adyacencia.put(e, resultado);
        return resultado;
    }

    /** Recorre el grafo completo (BFS) a partir de un estado, para tenerlo precalculado en caché. */
    public void construirGrafoCompleto(Estado inicio) {
        Deque<Estado> cola = new ArrayDeque<>();
        Set<Estado> visitados = new HashSet<>();
        cola.add(inicio);
        visitados.add(inicio);
        while (!cola.isEmpty()) {
            Estado actual = cola.poll();
            for (Estado vecino : vecinos(actual)) {
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }
    }

    /** Búsqueda en anchura (BFS): camino más corto entre dos vértices del grafo. */
    public List<Estado> caminoMasCorto(Estado origen, Estado destino) {
        Map<Estado, Estado> padres = new HashMap<>();
        Deque<Estado> cola = new ArrayDeque<>();
        cola.add(origen);
        padres.put(origen, null);

        while (!cola.isEmpty()) {
            Estado actual = cola.poll();
            if (actual.equals(destino)) break;
            for (Estado vecino : vecinos(actual)) {
                if (!padres.containsKey(vecino)) {
                    padres.put(vecino, actual);
                    cola.add(vecino);
                }
            }
        }

        if (!padres.containsKey(destino)) return Collections.emptyList();

        LinkedList<Estado> camino = new LinkedList<>();
        Estado paso = destino;
        while (paso != null) {
            camino.addFirst(paso);
            paso = padres.get(paso);
        }
        return camino;
    }

    /** Comprueba si existe una arista entre dos vértices, es decir, si el movimiento es legal. */
    public boolean sonVecinos(Estado a, Estado b) {
        return vecinos(a).contains(b);
    }
}
