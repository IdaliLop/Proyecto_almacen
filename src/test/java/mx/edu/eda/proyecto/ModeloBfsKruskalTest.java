package mx.edu.eda.proyecto;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import mx.edu.eda.proyecto.busqueda.BusquedaBFS;
import mx.edu.eda.proyecto.busqueda.EstadoBusqueda;
import mx.edu.eda.proyecto.modelo.MapaCuadricula;
import mx.edu.eda.proyecto.modelo.Posicion;
import mx.edu.eda.proyecto.voraces.Arista;
import mx.edu.eda.proyecto.voraces.Kruskal;
import mx.edu.eda.proyecto.voraces.UnionFind;
import org.junit.jupiter.api.Test;

class ModeloBfsKruskalTest {
    @Test void vecinosSonSoloOrtogonales() {
        var mapa = MapaCuadricula.desdeFilas("...", "...", "...");
        assertEquals(4, mapa.vecinos(new Posicion(1, 1)).size());
    }

    @Test void bfsEncuentraRutaMasCorta() {
        var mapa = MapaCuadricula.desdeFilas(".....", ".###.", ".....");
        var r = BusquedaBFS.buscar(mapa, new Posicion(0, 0), new Posicion(0, 4));
        assertEquals(EstadoBusqueda.SOLUCION, r.estado());
        assertEquals(4, r.costo());
    }

    @Test void bfsEnOrigenIgualAMetaCuestaCero() {
        var p = new Posicion(0, 0);
        var r = BusquedaBFS.buscar(MapaCuadricula.desdeFilas("."), p, p);
        assertEquals(0, r.costo());
        assertEquals(List.of(p), r.ruta());
    }

    @Test void bfsFallaSiNoHayConexion() {
        var mapa = MapaCuadricula.desdeFilas(".#.");
        var r = BusquedaBFS.buscar(mapa, new Posicion(0, 0), new Posicion(0, 2));
        assertEquals(EstadoBusqueda.FALLO, r.estado());
        assertEquals(-1, r.costo());
    }

    @Test void noAceptaInicioBloqueado() {
        var mapa = MapaCuadricula.desdeFilas("#.");
        assertThrows(IllegalArgumentException.class,
                () -> BusquedaBFS.buscar(mapa, new Posicion(0, 0), new Posicion(0, 1)));
    }

    @Test void unionFindDetectaCiclo() {
        var a = new Posicion(0, 0); var b = new Posicion(0, 1); var c = new Posicion(0, 2);
        var uf = new UnionFind<>(List.of(a, b, c));
        assertTrue(uf.unir(a, b));
        assertTrue(uf.unir(b, c));
        assertFalse(uf.unir(a, c));
    }

    @Test void kruskalEligePesoMinimo() {
        var a = new Posicion(0, 0); var b = new Posicion(0, 1); var c = new Posicion(0, 2);
        var aristas = List.of(new Arista(a, b, 4), new Arista(b, c, 2), new Arista(a, c, 9));
        var mst = Kruskal.minimoArbol(List.of(a, b, c), aristas);
        assertEquals(2, mst.size());
        assertEquals(6, mst.stream().mapToInt(Arista::peso).sum());
    }

    @Test void kruskalDevuelveBosqueSiHayComponentesSeparados() {
        var a = new Posicion(0, 0); var b = new Posicion(0, 1); var c = new Posicion(2, 0);
        var mst = Kruskal.minimoArbol(List.of(a, b, c), List.of(new Arista(a, b, 3)));
        assertEquals(1, mst.size());
    }
}
