package mx.edu.eda.proyecto.experimentos;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import javax.imageio.ImageIO;

public final class Graficador {
    private Graficador() {}

    public static void graficarMedianaTiempo(Path destino, java.util.List<Medicion> datos)
            throws IOException {
        Map<String, Long> medianas = datos.stream().collect(Collectors.groupingBy(
                Medicion::algoritmo, TreeMap::new,
                Collectors.collectingAndThen(Collectors.mapping(Medicion::nanosegundos,
                                Collectors.toList()), Graficador::mediana)));
        int ancho = 1000, alto = 600, margenIzq = 90, margenInf = 100;
        BufferedImage imagen = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = imagen.createGraphics();
        try {
            g.setColor(Color.WHITE); g.fillRect(0, 0, ancho, alto);
            g.setColor(Color.BLACK);
            g.drawString("Mediana de tiempo por algoritmo (ns)", margenIzq, 35);
            g.drawLine(margenIzq, 60, margenIzq, alto - margenInf);
            g.drawLine(margenIzq, alto - margenInf, ancho - 25, alto - margenInf);
            if (medianas.isEmpty()) return;
            long max = medianas.values().stream().mapToLong(Long::longValue).max().orElse(1L);
            int anchoBarra = Math.max(24, (ancho - margenIzq - 50) / medianas.size() - 15);
            int separacion = (ancho - margenIzq - 50) / medianas.size();
            int i = 0;
            for (var e : medianas.entrySet()) {
                int x = margenIzq + 10 + i * separacion;
                int h = (int) ((alto - margenInf - 90) * (double) e.getValue() / max);
                g.setColor(new Color(45, 112, 190));
                g.fillRect(x, alto - margenInf - h, anchoBarra, h);
                g.setColor(Color.BLACK);
                g.drawString(e.getKey(), x, alto - margenInf + 20);
                g.drawString(Long.toString(e.getValue()), x, alto - margenInf - h - 6);
                i++;
            }
        } finally {
            g.dispose();
        }
        if (destino.getParent() != null) Files.createDirectories(destino.getParent());
        ImageIO.write(imagen, "png", destino.toFile());
    }

    private static long mediana(java.util.List<Long> valores) {
        var ordenados = valores.stream().sorted(Comparator.naturalOrder()).toList();
        int n = ordenados.size();
        if (n == 0) return 0;
        if (n % 2 == 1) return ordenados.get(n / 2);
        return ordenados.get(n / 2 - 1) / 2 + ordenados.get(n / 2) / 2;
    }
}
