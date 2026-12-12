package mx.edu.eda.proyecto.busqueda;

import java.util.List;
import mx.edu.eda.proyecto.modelo.Posicion;

public record ResultadoBusqueda(
        EstadoBusqueda estado,
        List<Posicion> ruta,
        int nodosExpandidos,
        int nodosGenerados) {
    public ResultadoBusqueda {
        ruta = List.copyOf(ruta);
    }

    public int costo() {
        return ruta.isEmpty() ? -1 : ruta.size() - 1;
    }
}
