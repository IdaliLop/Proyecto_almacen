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

public final class BusquedaDLS {
    private BusquedaDLS() {}

    public static ResultadoBusqueda buscar(MapaAlmacen mapa, Posicion inicio, Posicion meta, int limite) {
        BusquedaComun.validar(mapa, inicio, meta);
        if (limite < 0) throw new IllegalArgumentException("El límite no puede ser negativo");
        Contexto c = new Contexto(mapa, inicio, meta);
        EstadoBusqueda estado = visitar(c, inicio, 0, limite);
        return new ResultadoBusqueda(estado, c.rutaEncontrada, c.expandidos, c.generados);
    }

    private static EstadoBusqueda visitar(Contexto c, Posicion actual, int profundidad, int limite) {
        if (actual.equals(c.meta)) {
            c.rutaEncontrada = List.copyOf(c.rutaActual);
            return EstadoBusqueda.SOLUCION;
        }
        if (profundidad == limite) {
            boolean haySucesorNoVisitado = c.mapa.vecinos(actual).stream()
                    .anyMatch(p -> !c.enRuta.contains(p));
            return haySucesorNoVisitado ? EstadoBusqueda.CORTE : EstadoBusqueda.FALLO;
        }
        c.expandidos++;
        boolean huboCorte = false;
        for (Posicion vecino : c.mapa.vecinos(actual)) {
            if (c.enRuta.contains(vecino)) continue;
            int nuevaProfundidad = profundidad + 1;
            Integer mejor = c.mejorProfundidad.get(vecino);
            if (mejor != null && mejor <= nuevaProfundidad) continue;
            c.mejorProfundidad.put(vecino, nuevaProfundidad);
            c.generados++;
            c.rutaActual.addLast(vecino);
            c.enRuta.add(vecino);
            EstadoBusqueda estadoHijo = visitar(c, vecino, nuevaProfundidad, limite);
            c.rutaActual.removeLast();
            c.enRuta.remove(vecino);
            if (estadoHijo == EstadoBusqueda.SOLUCION) return estadoHijo;
            if (estadoHijo == EstadoBusqueda.CORTE) huboCorte = true;
        }
        return huboCorte ? EstadoBusqueda.CORTE : EstadoBusqueda.FALLO;
    }

    private static final class Contexto {
        final MapaAlmacen mapa;
        final Posicion meta;
        final Deque<Posicion> rutaActual = new ArrayDeque<>();
        final Set<Posicion> enRuta = new HashSet<>();
        final Map<Posicion, Integer> mejorProfundidad = new HashMap<>();
        List<Posicion> rutaEncontrada = List.of();
        int expandidos = 0, generados = 1;

        Contexto(MapaAlmacen mapa, Posicion inicio, Posicion meta) {
            this.mapa = mapa;
            this.meta = meta;
            rutaActual.addLast(inicio);
            enRuta.add(inicio);
            mejorProfundidad.put(inicio, 0);
        }
    }
}
