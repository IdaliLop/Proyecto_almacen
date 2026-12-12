package mx.edu.eda.proyecto.heuristicas;

import mx.edu.eda.proyecto.modelo.Posicion;

public final class HeuristicaEuclidiana {
    private HeuristicaEuclidiana() {}

    public static double calcular(Posicion p, Posicion meta) {
        int df = p.fila() - meta.fila();
        int dc = p.columna() - meta.columna();
        return Math.sqrt((double) df * df + (double) dc * dc);
    }
}
