package mx.edu.eda.proyecto.voraces;

import mx.edu.eda.proyecto.modelo.Posicion;

public record Arista(Posicion a, Posicion b, int peso) {
    public Arista {
        if (a == null || b == null) throw new IllegalArgumentException("Extremos obligatorios");
        if (peso < 0) throw new IllegalArgumentException("El peso no puede ser negativo");
    }
}
