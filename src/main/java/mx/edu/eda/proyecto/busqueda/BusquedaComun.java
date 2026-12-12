package mx.edu.eda.proyecto.busqueda;

import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import mx.edu.eda.proyecto.modelo.MapaAlmacen;
import mx.edu.eda.proyecto.modelo.Posicion;

public final class BusquedaComun {
    private BusquedaComun() {}

    public static void validar(MapaAlmacen mapa, Posicion inicio, Posicion meta) {
        Objects.requireNonNull(mapa);
        Objects.requireNonNull(inicio);
        Objects.requireNonNull(meta);
        if (!mapa.esTransitable(inicio) || !mapa.esTransitable(meta)) {
            throw new IllegalArgumentException("Inicio y meta deben ser transitables");
        }
    }

    public static java.util.List<Posicion> reconstruir(Map<Posicion, Posicion> padre, Posicion meta) {
        LinkedList<Posicion> ruta = new LinkedList<>();
        for (Posicion p = meta; p != null; p = padre.get(p)) ruta.addFirst(p);
        return java.util.List.copyOf(ruta);
    }
}
