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

public final class AEstrella {
    private AEstrella() {}

    public static ResultadoBusqueda buscar(MapaAlmacen mapa, Posicion inicio, Posicion meta,
            ToDoubleFunction<Posicion> heuristica) {
        BusquedaComun.validar(mapa, inicio, meta);
        if (heuristica == null) throw new IllegalArgumentException("La heurística es obligatoria");
        record Entrada(Posicion posicion, int g, double f, long orden) {}
        PriorityQueue<Entrada> abierta = new PriorityQueue<>(Comparator
                .comparingDouble(Entrada::f).thenComparingLong(Entrada::orden));
        Map<Posicion, Integer> costo = new HashMap<>();
        Map<Posicion, Posicion> padre = new HashMap<>();
        Set<Posicion> cerrados = new HashSet<>();
        long orden = 0;
        int expandidos = 0, generados = 1;
        costo.put(inicio, 0);
        padre.put(inicio, null);
        abierta.add(new Entrada(inicio, 0, heuristica.applyAsDouble(inicio), orden++));

        while (!abierta.isEmpty()) {
            Entrada actual = abierta.remove();
            if (actual.g() != costo.getOrDefault(actual.posicion(), Integer.MAX_VALUE)) continue;
            if (!cerrados.add(actual.posicion())) continue;
            if (actual.posicion().equals(meta)) {
                return new ResultadoBusqueda(EstadoBusqueda.SOLUCION,
                        BusquedaComun.reconstruir(padre, meta), expandidos, generados);
            }
            expandidos++;
            for (Posicion vecino : mapa.vecinos(actual.posicion())) {
                int nuevoG = actual.g() + 1;
                if (nuevoG >= costo.getOrDefault(vecino, Integer.MAX_VALUE)) continue;
                boolean nuevo = !costo.containsKey(vecino);
                costo.put(vecino, nuevoG);
                padre.put(vecino, actual.posicion());
                cerrados.remove(vecino);
                double f = nuevoG + heuristica.applyAsDouble(vecino);
                abierta.add(new Entrada(vecino, nuevoG, f, orden++));
                if (nuevo) generados++;
            }
        }
        return new ResultadoBusqueda(EstadoBusqueda.FALLO, List.of(), expandidos, generados);
    }
}
