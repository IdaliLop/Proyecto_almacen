package mx.edu.eda.proyecto.voraces;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import mx.edu.eda.proyecto.modelo.Posicion;

public final class Prim {
    private Prim() {}

    public static List<Arista> minimoArbol(List<Posicion> vertices, List<Arista> aristas) {
        Map<Posicion, List<Arista>> adyacencia = new HashMap<>();
        for (Posicion v : vertices) adyacencia.put(v, new ArrayList<>());
        for (Arista e : aristas) {
            if (!adyacencia.containsKey(e.a()) || !adyacencia.containsKey(e.b())) {
                throw new IllegalArgumentException("La arista contiene un vértice desconocido");
            }
            adyacencia.get(e.a()).add(e);
            adyacencia.get(e.b()).add(e);
        }

        Comparator<Arista> porPeso = Comparator.comparingInt(Arista::peso)
                .thenComparingInt(e -> e.a().fila())
                .thenComparingInt(e -> e.a().columna())
                .thenComparingInt(e -> e.b().fila())
                .thenComparingInt(e -> e.b().columna());
        PriorityQueue<Arista> frontera = new PriorityQueue<>(porPeso);
        Set<Posicion> visitados = new HashSet<>();
        List<Arista> bosque = new ArrayList<>();

        // Si el grafo está desconectado, inicia Prim desde cada componente.
        for (Posicion raiz : vertices) {
            if (!visitados.add(raiz)) continue;
            frontera.addAll(adyacencia.getOrDefault(raiz, List.of()));
            while (!frontera.isEmpty()) {
                Arista e = frontera.remove();
                boolean aVisitado = visitados.contains(e.a());
                boolean bVisitado = visitados.contains(e.b());
                if (aVisitado == bVisitado) continue;
                Posicion nuevo = aVisitado ? e.b() : e.a();
                visitados.add(nuevo);
                bosque.add(e);
                frontera.addAll(adyacencia.getOrDefault(nuevo, List.of()));
            }
        }
        return List.copyOf(bosque);
    }
}
