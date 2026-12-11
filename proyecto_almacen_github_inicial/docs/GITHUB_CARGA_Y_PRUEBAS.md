# GitHub, video y pruebas: lista de entrega

## Qué debe estar en el repositorio

- [ ] `pom.xml` configurado para Java 17 y JUnit 5.
- [ ] Maven Wrapper (`mvnw.cmd`, `mvnw` y `.mvn/wrapper/`).
- [ ] Código fuente bajo `src/main/java/mx/edu/eda/proyecto/` con `modelo`, `datos`, `busqueda`, `heuristicas`, `voraces` y `experimentos`.
- [ ] Pruebas JUnit 5 bajo `src/test/java/`; mínimo 15, con resultados conocidos y casos borde.
- [ ] Mapa y escenarios originales, más `data/FUENTES.md` con enlace, fecha y licencia.
- [ ] CSV y gráficas realmente generados en `results/`.
- [ ] `docs/USO_IA_Y_PROMPTS.md` con declaración de IA y lista de prompts.
- [ ] Propuesta de 1–2 páginas y reporte técnico de 8–12 páginas.
- [ ] `docs/enlace_video.md` con enlace accesible al video de hasta 5 minutos.
- [ ] `README.md` con instrucciones que sí funcionen en el repositorio.
- [ ] `.gitignore` que excluya `target/` y archivos temporales, sin ocultar datos o resultados que deban entregarse.

No subas como terminados elementos que todavía no existen. El README anterior afirma que hay código, 29 pruebas, datos y resultados; conserva esas afirmaciones solo si cada elemento está en el repo y se puede reproducir.

## Matriz sugerida de pruebas

Escribe pruebas pequeñas y deterministas; nombra cada test según lo que verifica. Esta matriz propone 20 casos para superar el mínimo de 15:

| # | Componente | Caso y resultado esperado |
|---|---|---|
| 1 | Grafo | Un mapa 2×2 abierto produce 4 nodos y 4 aristas no dirigidas. |
| 2 | Grafo | Una celda bloqueada no aparece como nodo ni como destino de una arista. |
| 3 | BFS | En un grafo con dos rutas, devuelve la de menor número de aristas. |
| 4 | BFS | Origen igual a destino: camino de un nodo y costo 0. |
| 5 | BFS | Grafo desconectado: estado de fallo y sin camino. |
| 6 | DFS recursiva | Encuentra una ruta válida en un grafo con ciclo y no repite estados indefinidamente. |
| 7 | DFS iterativa | Encuentra una ruta válida en el mismo grafo cíclico. |
| 8 | DLS | Encuentra la meta cuando su profundidad es exactamente el límite. |
| 9 | DLS | Límite 0 y origen igual a destino: solución inmediata. |
| 10 | DLS | Límite 0 con meta alcanzable después: devuelve CORTE, no FALLO. |
| 11 | DLS | Meta realmente desconectada: devuelve FALLO. |
| 12 | IDS | Encuentra una solución de profundidad mínima en un grafo pequeño. |
| 13 | IDS | Registra los nodos generados para cada límite ejecutado. |
| 14 | A* Manhattan | El costo coincide con BFS en una cuadrícula pequeña con obstáculos. |
| 15 | A* euclidiana | El costo coincide con BFS en una cuadrícula ortogonal pequeña. |
| 16 | Heurísticas | Manhattan y euclidiana valen 0 en la meta y nunca son negativas. |
| 17 | Union-Find | `union` combina conjuntos y `find` reporta el mismo representante. |
| 18 | Kruskal | Grafo ponderado conocido: devuelve un árbol de peso mínimo esperado. |
| 19 | Prim | Devuelve el mismo peso total que Kruskal en el grafo con empates. |
| 20 | Integración de datos | El mapa cargado cumple mínimos de nodos/aristas; escenarios cargan coordenadas transitables. |

Añade pruebas de validación de rutas (pasos ortogonales, celdas libres y costo igual al número de aristas). Documenta cómo se representa un MST en grafos desconectados. La consigna exige un solo resultado conocido y cobertura de los casos borde indicados; esta matriz es una propuesta, no evidencia de que los tests ya existan.

## Evidencia para la grabación

- [ ] Mostrar el comando de pruebas y el resumen real de JUnit.
- [ ] Ejecutar BFS y A* sobre el mismo par; mostrar ruta y costo.
- [ ] Cambiar Manhattan por euclidiana y explicar la diferencia de expansiones.
- [ ] Mostrar DLS con un límite pequeño para distinguir CORTE de FALLO.
- [ ] Ejecutar Kruskal y Prim sobre el mismo grafo y comparar sus pesos.
- [ ] Explicar los datos, la regla de movimientos y una limitación del experimento.
- [ ] Mantener el video dentro de 5 minutos y probar permisos del enlace.

## Reparto propuesto

- **Integrante 1:** modelo/lector, BFS, DLS, Kruskal y Union-Find, heurística Manhattan; pruebas relacionadas e integración de GitHub.
- **Integrante 2:** DFS recursiva e iterativa, IDS, Prim, heurística euclidiana; pruebas relacionadas y coordinación del video.
- **Ambos:** motor A*, revisión cruzada, compilación, experimentos, análisis y defensa. Ajusten el reparto si alguna tarea no coincide con lo que cada persona efectivamente implementará.

Cada integrante debe hacer al menos una búsqueda no informada y un algoritmo voraz, revisar el código del otro y mantener sus propios commits. No creen commits retrospectivos ficticios.

## Pasos de Git

Desde la carpeta del proyecto, después de crear y revisar los archivos:

```powershell
git init
git add README.md pom.xml .mvn mvnw.cmd src data docs results
git commit -m "Prepara estructura del proyecto"
git branch -M main
git remote add origin https://github.com/USUARIO/REPOSITORIO.git
git push -u origin main
.\mvnw.cmd test
.\mvnw.cmd package
git tag v1.0
git push origin v1.0
```

Ajusta la lista de `git add` a las rutas que sí existan. Si el repo ya está inicializado, no repitas `git init`; verifica `git status`, `git remote -v` y `git tag` antes de publicar. Comparte el enlace del repositorio con el docente y con el equipo.
