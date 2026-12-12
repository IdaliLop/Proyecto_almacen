package mx.edu.eda.proyecto.experimentos;

import mx.edu.eda.proyecto.busqueda.EstadoBusqueda;

public record Medicion(String algoritmo, String escenario, int repeticion,
        long nanosegundos, EstadoBusqueda estado, int costo,
        int nodosExpandidos, int nodosGenerados) {}
