package mx.edu.eda.proyecto.busqueda;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.ToDoubleFunction;
import mx.edu.eda.proyecto.modelo.MapaAlmacen;
import mx.edu.eda.proyecto.modelo.Posicion;

/** Búsqueda voraz por mejor heurística h(n); se añade si el docente exige una voraz por integrante. */
public final class BusquedaVoraz {
    private BusquedaVoraz() {}

    public static ResultadoBusqueda buscar(MapaAlmacen mapa, Posicion inicio, Posicion meta,
            ToDoubleFunction<Posicion> heuristica) {
        BusquedaComun.validar(mapa, inicio, meta);
        record Entrada(Posicion posicion, double h, long orden) {}
        PriorityQueue<Entrada> abierta = new PriorityQueue<>(Comparator
                .comparingDouble(Entrada::h).thenComparingLong(Entrada::orden));
        Map<Posicion, Posicion> padre = new HashMap<>();
        Set<Posicion> visitados = new HashSet<>();
        long orden = 0;
        int expandidos = 0, generados = 1;
        padre.put(inicio, null);
        abierta.add(new Entrada(inicio, heuristica.applyAsDouble(inicio), orden++));
        while (!abierta.isEmpty()) {
            Posicion actual = abierta.remove().posicion();
            if (!visitados.add(actual)) continue;
            if (actual.equals(meta)) {
                return new ResultadoBusqueda(EstadoBusqueda.SOLUCION,
                        BusquedaComun.reconstruir(padre, meta), expandidos, generados);
            }
            expandidos++;
            for (Posicion vecino : mapa.vecinos(actual)) {
                if (padre.containsKey(vecino)) continue;
                padre.put(vecino, actual);
                abierta.add(new Entrada(vecino, heuristica.applyAsDouble(vecino), orden++));
                generados++;
            }
        }
        return new ResultadoBusqueda(EstadoBusqueda.FALLO, List.of(), expandidos, generados);
    }
}
