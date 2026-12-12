package mx.edu.eda.proyecto;

import java.nio.file.Path;
import mx.edu.eda.proyecto.busqueda.AEstrella;
import mx.edu.eda.proyecto.busqueda.BusquedaBFS;
import mx.edu.eda.proyecto.datos.LectorEscenarios;
import mx.edu.eda.proyecto.heuristicas.HeuristicaEuclidiana;
import mx.edu.eda.proyecto.heuristicas.HeuristicaManhattan;
import mx.edu.eda.proyecto.modelo.MapaCuadricula;

public final class App {
    private App() {}

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.out.println("Uso: java mx.edu.eda.proyecto.App <mapa.map> <escenarios.scen> [indice]");
            return;
        }
        var mapa = MapaCuadricula.cargar(Path.of(args[0]));
        var pares = LectorEscenarios.cargar(Path.of(args[1]));
        if (pares.isEmpty()) throw new IllegalArgumentException("El archivo .scen no contiene pares");
        int indice = args.length >= 3 ? Integer.parseInt(args[2]) : 0;
        if (indice < 0 || indice >= pares.size()) throw new IndexOutOfBoundsException("Índice de escenario inválido");
        var par = pares.get(indice);

        var bfs = BusquedaBFS.buscar(mapa, par.inicio(), par.meta());
        var manhattan = AEstrella.buscar(mapa, par.inicio(), par.meta(),
                p -> HeuristicaManhattan.calcular(p, par.meta()));
        var euclidiana = AEstrella.buscar(mapa, par.inicio(), par.meta(),
                p -> HeuristicaEuclidiana.calcular(p, par.meta()));

        System.out.printf("BFS: estado=%s costo=%d expandidos=%d%n",
                bfs.estado(), bfs.costo(), bfs.nodosExpandidos());
        System.out.printf("A* Manhattan: estado=%s costo=%d expandidos=%d%n",
                manhattan.estado(), manhattan.costo(), manhattan.nodosExpandidos());
        System.out.printf("A* Euclidiana: estado=%s costo=%d expandidos=%d%n",
                euclidiana.estado(), euclidiana.costo(), euclidiana.nodosExpandidos());
    }
}
