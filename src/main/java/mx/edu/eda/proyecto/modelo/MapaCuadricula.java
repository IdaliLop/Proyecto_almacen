package mx.edu.eda.proyecto.modelo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class MapaCuadricula implements MapaAlmacen {
    private final char[][] celdas;

    private MapaCuadricula(char[][] celdas) {
        this.celdas = celdas;
    }

    public static MapaCuadricula cargar(Path archivo) throws IOException {
        List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
        int alto = valorHeader(lineas, "height");
        int ancho = valorHeader(lineas, "width");
        int indiceMapa = -1;
        for (int i = 0; i < lineas.size(); i++) {
            if (lineas.get(i).trim().equals("map")) {
                indiceMapa = i;
                break;
            }
        }
        if (indiceMapa < 0 || indiceMapa + alto >= lineas.size()) {
            throw new IOException("Encabezado o filas de mapa incompletas: " + archivo);
        }
        char[][] celdas = new char[alto][ancho];
        for (int f = 0; f < alto; f++) {
            String fila = lineas.get(indiceMapa + f + 1);
            if (fila.length() != ancho) {
                throw new IOException("Ancho incorrecto en la fila " + f);
            }
            celdas[f] = fila.toCharArray();
        }
        return new MapaCuadricula(celdas);
    }

    public static MapaCuadricula desdeFilas(String... filas) {
        if (filas.length == 0) throw new IllegalArgumentException("El mapa no puede estar vacío");
        int ancho = filas[0].length();
        if (ancho == 0) throw new IllegalArgumentException("Las filas no pueden estar vacías");
        char[][] celdas = new char[filas.length][];
        for (int i = 0; i < filas.length; i++) {
            if (filas[i].length() != ancho) throw new IllegalArgumentException("Filas de distinto ancho");
            celdas[i] = filas[i].toCharArray();
        }
        return new MapaCuadricula(celdas);
    }

    private static int valorHeader(List<String> lineas, String clave) throws IOException {
        for (String linea : lineas) {
            String[] partes = linea.trim().split("\\s+");
            if (partes.length == 2 && partes[0].equals(clave)) {
                try {
                    return Integer.parseInt(partes[1]);
                } catch (NumberFormatException e) {
                    throw new IOException("Valor inválido en encabezado: " + linea, e);
                }
            }
        }
        throw new IOException("Falta el encabezado " + clave);
    }

    @Override
    public boolean esTransitable(Posicion p) {
        return p.fila() >= 0 && p.fila() < celdas.length
                && p.columna() >= 0 && p.columna() < celdas[0].length
                && ".GS".indexOf(celdas[p.fila()][p.columna()]) >= 0;
    }

    @Override
    public List<Posicion> vecinos(Posicion p) {
        if (!esTransitable(p)) return List.of();
        int[][] cambios = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
        List<Posicion> vecinos = new ArrayList<>(4);
        for (int[] d : cambios) {
            Posicion q = new Posicion(p.fila() + d[0], p.columna() + d[1]);
            if (esTransitable(q)) vecinos.add(q);
        }
        return List.copyOf(vecinos);
    }

    @Override
    public int celdasTransitables() {
        int total = 0;
        for (int f = 0; f < celdas.length; f++) {
            for (int c = 0; c < celdas[f].length; c++) {
                if (esTransitable(new Posicion(f, c))) total++;
            }
        }
        return total;
    }
}
