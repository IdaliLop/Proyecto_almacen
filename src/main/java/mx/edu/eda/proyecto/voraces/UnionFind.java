package mx.edu.eda.proyecto.voraces;

import java.util.HashMap;
import java.util.Map;

public final class UnionFind<T> {
    private final Map<T, T> padre = new HashMap<>();
    private final Map<T, Integer> rango = new HashMap<>();

    public UnionFind(Iterable<T> elementos) {
        for (T x : elementos) {
            padre.put(x, x);
            rango.put(x, 0);
        }
    }

    public T buscar(T x) {
        T p = padre.get(x);
        if (p == null) throw new IllegalArgumentException("Elemento no registrado: " + x);
        if (!p.equals(x)) padre.put(x, buscar(p));
        return padre.get(x);
    }

    public boolean unir(T a, T b) {
        T ra = buscar(a), rb = buscar(b);
        if (ra.equals(rb)) return false;
        int xa = rango.get(ra), xb = rango.get(rb);
        if (xa < xb) padre.put(ra, rb);
        else if (xa > xb) padre.put(rb, ra);
        else {
            padre.put(rb, ra);
            rango.put(ra, xa + 1);
        }
        return true;
    }
}
