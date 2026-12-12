package mx.edu.eda.proyecto.modelo;

import java.util.List;

public interface MapaAlmacen {
    boolean esTransitable(Posicion posicion);
    List<Posicion> vecinos(Posicion posicion);
    int celdasTransitables();
}
