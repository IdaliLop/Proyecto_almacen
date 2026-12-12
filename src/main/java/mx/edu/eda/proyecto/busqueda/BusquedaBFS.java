package mx.edu.eda.proyecto.busqueda;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mx.edu.eda.proyecto.modelo.MapaAlmacen;
import mx.edu.eda.proyecto.modelo.Posicion;

public final class BusquedaBFS {
    private BusquedaBFS() {}

    public static ResultadoBusqueda buscar(MapaAlmacen mapa, Posicion inicio, Posicion meta) {
        BusquedaComun.validar(mapa, inicio, meta);
        ArrayDeque<Posicion> cola = new ArrayDeque<>();
        Map<Posicion, Posicion> padre = new HashMap<>();
        cola.addLast(inicio);
        padre.put(inicio, null);
        int expandidos = 0;
        int generados = 1;
        while (!cola.isEmpty()) {
            Posicion actual = cola.removeFirst();
            if (actual.equals(meta)) {
                return new ResultadoBusqueda(EstadoBusqueda.SOLUCION,
                        BusquedaComun.reconstruir(padre, meta), expandidos, generados);
            }
            expandidos++;
            for (Posicion vecino : mapa.vecinos(actual)) {
                if (padre.containsKey(vecino)) continue;
                padre.put(vecino, actual);
                cola.addLast(vecino);
                generados++;
            }
        }
        return new ResultadoBusqueda(EstadoBusqueda.FALLO, List.of(), expandidos, generados);
    }
}
