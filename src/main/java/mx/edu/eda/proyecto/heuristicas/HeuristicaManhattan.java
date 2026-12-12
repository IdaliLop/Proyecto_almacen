package mx.edu.eda.proyecto.heuristicas;

import mx.edu.eda.proyecto.modelo.Posicion;

public final class HeuristicaManhattan {
    private HeuristicaManhattan() {}

    public static double calcular(Posicion p, Posicion meta) {
        return Math.abs(p.fila() - meta.fila()) + Math.abs(p.columna() - meta.columna());
    }
}
