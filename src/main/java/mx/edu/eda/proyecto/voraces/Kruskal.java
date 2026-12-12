package mx.edu.eda.proyecto.voraces;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import mx.edu.eda.proyecto.modelo.Posicion;

public final class Kruskal {
    private Kruskal() {}

    public static List<Arista> minimoArbol(List<Posicion> vertices, List<Arista> aristas) {
        UnionFind<Posicion> uf = new UnionFind<>(vertices);
        List<Arista> ordenadas = new ArrayList<>(aristas);
        ordenadas.sort(Comparator.comparingInt(Arista::peso));
        List<Arista> resultado = new ArrayList<>();
        for (Arista arista : ordenadas) {
            if (uf.unir(arista.a(), arista.b())) resultado.add(arista);
            if (resultado.size() == vertices.size() - 1) break;
        }
        return List.copyOf(resultado);
    }
}
