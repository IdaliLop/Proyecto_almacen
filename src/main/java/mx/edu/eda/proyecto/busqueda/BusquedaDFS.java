package mx.edu.eda.proyecto.busqueda;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mx.edu.eda.proyecto.modelo.MapaAlmacen;
import mx.edu.eda.proyecto.modelo.Posicion;

public final class BusquedaDFS {
    private BusquedaDFS() {}

    public static ResultadoBusqueda iterativa(MapaAlmacen mapa, Posicion inicio, Posicion meta) {
        BusquedaComun.validar(mapa, inicio, meta);
        Deque<Posicion> pila = new ArrayDeque<>();
        Map<Posicion, Posicion> padre = new HashMap<>();
        pila.push(inicio);
        padre.put(inicio, null);
        int expandidos = 0, generados = 1;
        while (!pila.isEmpty()) {
            Posicion actual = pila.pop();
            if (actual.equals(meta)) {
                return new ResultadoBusqueda(EstadoBusqueda.SOLUCION,
                        BusquedaComun.reconstruir(padre, meta), expandidos, generados);
            }
            expandidos++;
            List<Posicion> vecinos = mapa.vecinos(actual);
            // Se insertan al revés para visitar primero arriba, derecha, abajo, izquierda.
            for (int i = vecinos.size() - 1; i >= 0; i--) {
                Posicion vecino = vecinos.get(i);
                if (padre.containsKey(vecino)) continue;
                padre.put(vecino, actual);
                pila.push(vecino);
                generados++;
            }
        }
        return new ResultadoBusqueda(EstadoBusqueda.FALLO, List.of(), expandidos, generados);
    }

    public static ResultadoBusqueda recursiva(MapaAlmacen mapa, Posicion inicio, Posicion meta) {
        BusquedaComun.validar(mapa, inicio, meta);
        Map<Posicion, Posicion> padre = new HashMap<>();
        Set<Posicion> visitados = new HashSet<>();
        Contadores c = new Contadores();
        padre.put(inicio, null);
        visitados.add(inicio);
        boolean encontro = dfs(mapa, inicio, meta, padre, visitados, c);
        return new ResultadoBusqueda(encontro ? EstadoBusqueda.SOLUCION : EstadoBusqueda.FALLO,
                encontro ? BusquedaComun.reconstruir(padre, meta) : List.of(),
                c.expandidos, c.generados);
    }

    private static boolean dfs(MapaAlmacen mapa, Posicion actual, Posicion meta,
            Map<Posicion, Posicion> padre, Set<Posicion> visitados, Contadores c) {
        if (actual.equals(meta)) return true;
        c.expandidos++;
        for (Posicion vecino : mapa.vecinos(actual)) {
            if (!visitados.add(vecino)) continue;
            padre.put(vecino, actual);
            c.generados++;
            if (dfs(mapa, vecino, meta, padre, visitados, c)) return true;
        }
        return false;
    }

    private static final class Contadores {
        int expandidos = 0;
        int generados = 1;
    }
}
