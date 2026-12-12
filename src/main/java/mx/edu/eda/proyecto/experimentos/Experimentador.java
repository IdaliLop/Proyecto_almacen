package mx.edu.eda.proyecto.experimentos;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mx.edu.eda.proyecto.busqueda.ResultadoBusqueda;
import mx.edu.eda.proyecto.datos.ParEscenario;
import mx.edu.eda.proyecto.modelo.MapaAlmacen;

public final class Experimentador {
    private Experimentador() {}

    @FunctionalInterface
    public interface Algoritmo {
        ResultadoBusqueda ejecutar(MapaAlmacen mapa, ParEscenario par);
    }

    public static List<Medicion> medir(MapaAlmacen mapa, List<ParEscenario> pares,
            Map<String, Algoritmo> algoritmos, int repeticiones) {
        if (repeticiones < 1) throw new IllegalArgumentException("Se requiere al menos una repetición");
        List<Medicion> mediciones = new ArrayList<>();
        int cantidad = Math.min(10, pares.size());
        for (int i = 0; i < cantidad; i++) {
            ParEscenario par = pares.get(i);
            String nombreEscenario = "par-" + (i + 1);
            for (var entrada : algoritmos.entrySet()) {
                for (int repeticion = 1; repeticion <= repeticiones; repeticion++) {
                    long inicio = System.nanoTime();
                    ResultadoBusqueda r = entrada.getValue().ejecutar(mapa, par);
                    long tiempo = System.nanoTime() - inicio;
                    mediciones.add(new Medicion(entrada.getKey(), nombreEscenario, repeticion,
                            tiempo, r.estado(), r.costo(), r.nodosExpandidos(), r.nodosGenerados()));
                }
            }
        }
        return List.copyOf(mediciones);
    }
}
