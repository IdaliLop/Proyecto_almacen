package mx.edu.eda.proyecto.experimentos;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class EscritorCsv {
    private EscritorCsv() {}

    public static void escribir(Path destino, List<Medicion> datos) throws IOException {
        if (destino.getParent() != null) Files.createDirectories(destino.getParent());
        StringBuilder csv = new StringBuilder(
                "algoritmo,escenario,repeticion,nanosegundos,estado,costo,nodos_expandidos,nodos_generados\n");
        for (Medicion m : datos) {
            csv.append(campo(m.algoritmo())).append(',')
                    .append(campo(m.escenario())).append(',')
                    .append(m.repeticion()).append(',').append(m.nanosegundos()).append(',')
                    .append(m.estado()).append(',').append(m.costo()).append(',')
                    .append(m.nodosExpandidos()).append(',').append(m.nodosGenerados()).append('\n');
        }
        Files.writeString(destino, csv.toString(), StandardCharsets.UTF_8);
    }

    private static String campo(String valor) {
        return "\"" + valor.replace("\"", "\"\"") + "\"";
    }
}
