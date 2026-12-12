package mx.edu.eda.proyecto.busqueda;

import java.util.List;
import mx.edu.eda.proyecto.modelo.MapaAlmacen;
import mx.edu.eda.proyecto.modelo.Posicion;

public final class BusquedaIDS {
    private BusquedaIDS() {}

    public static ResultadoBusqueda buscar(MapaAlmacen mapa, Posicion inicio, Posicion meta) {
        BusquedaComun.validar(mapa, inicio, meta);
        int expandidos = 0, generados = 0;
        for (int limite = 0; limite < mapa.celdasTransitables(); limite++) {
            ResultadoBusqueda r = BusquedaDLS.buscar(mapa, inicio, meta, limite);
            expandidos += r.nodosExpandidos();
            generados += r.nodosGenerados();
            if (r.estado() == EstadoBusqueda.SOLUCION) {
                return new ResultadoBusqueda(EstadoBusqueda.SOLUCION, r.ruta(), expandidos, generados);
            }
            if (r.estado() == EstadoBusqueda.FALLO) {
                return new ResultadoBusqueda(EstadoBusqueda.FALLO, List.of(), expandidos, generados);
            }
        }
        return new ResultadoBusqueda(EstadoBusqueda.FALLO, List.of(), expandidos, generados);
    }
}
