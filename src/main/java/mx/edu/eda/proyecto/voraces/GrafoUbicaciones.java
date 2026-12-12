package mx.edu.eda.proyecto.voraces;

import java.util.ArrayList;
import java.util.List;
import mx.edu.eda.proyecto.busqueda.BusquedaBFS;
import mx.edu.eda.proyecto.busqueda.EstadoBusqueda;
import mx.edu.eda.proyecto.modelo.MapaAlmacen;
import mx.edu.eda.proyecto.modelo.Posicion;

public final class GrafoUbicaciones {
    private GrafoUbicaciones() {}

    public static List<Arista> construirAristas(MapaAlmacen mapa, List<Posicion> vertices) {
        List<Arista> aristas = new ArrayList<>();
        for (int i = 0; i < vertices.size(); i++) {
            for (int j = i + 1; j < vertices.size(); j++) {
                Posicion a = vertices.get(i), b = vertices.get(j);
                var ruta = BusquedaBFS.buscar(mapa, a, b);
                if (ruta.estado() == EstadoBusqueda.SOLUCION) {
                    aristas.add(new Arista(a, b, ruta.costo()));
                }
            }
        }
        return List.copyOf(aristas);
    }
}
