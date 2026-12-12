package mx.edu.eda.proyecto.datos;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import mx.edu.eda.proyecto.modelo.Posicion;

public final class LectorEscenarios {
    private LectorEscenarios() {}

    public static List<ParEscenario> cargar(Path archivo) throws IOException {
        List<ParEscenario> pares = new ArrayList<>();
        for (String linea : Files.readAllLines(archivo, StandardCharsets.UTF_8)) {
            String s = linea.trim();
            if (s.isEmpty() || s.startsWith("version")) continue;
            String[] x = s.split("\\s+");
            if (x.length < 8) throw new IOException("Fila .scen incompleta: " + linea);
            try {
                // Moving AI guarda x,y; Posicion usa fila,columna.
                Posicion inicio = new Posicion(Integer.parseInt(x[5]), Integer.parseInt(x[4]));
                Posicion meta = new Posicion(Integer.parseInt(x[7]), Integer.parseInt(x[6]));
                pares.add(new ParEscenario(inicio, meta));
            } catch (NumberFormatException e) {
                throw new IOException("Coordenada inválida: " + linea, e);
            }
        }
        return List.copyOf(pares);
    }
}
