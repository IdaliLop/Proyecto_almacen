# Plan de pruebas JUnit 5

Usen grafos pequeños de resultados conocidos. La entrega requiere al menos 15 pruebas; esta propuesta lista 20 para cubrir algoritmos y casos borde. Cada integrante escribe tests para sus componentes y revisa los del otro.

| # | Área | Caso | Resultado esperado |
|---:|---|---|---|
| 1 | Grafo | Cuadrícula 2×2 libre | 4 nodos y 4 aristas no dirigidas |
| 2 | Grafo | Celdas bloqueadas | No son nodos ni se atraviesan |
| 3 | BFS | Dos rutas de distinta longitud | Devuelve la de menor número de aristas |
| 4 | BFS | Origen = meta | Costo 0, camino de un nodo |
| 5 | BFS | Componentes desconectadas | Sin solución |
| 6 | DFS recursiva | Grafo cíclico | Ruta válida; sin repetición infinita |
| 7 | DFS iterativa | Grafo cíclico | Ruta válida; sin repetición infinita |
| 8 | DLS | Meta a profundidad igual al límite | SOLUCIÓN |
| 9 | DLS | Límite 0, origen = meta | SOLUCIÓN |
| 10 | DLS | Límite 0, meta alcanzable a más profundidad | CORTE |
| 11 | DLS | Meta desconectada | FALLO |
| 12 | IDS | Meta con dos rutas posibles | Solución de menor profundidad |
| 13 | IDS | Límites sucesivos | Registra nodos generados en cada iteración |
| 14 | A* Manhattan | Cuadrícula con obstáculo | Costo igual a BFS |
| 15 | A* Euclidiana | Cuadrícula ortogonal | Costo igual a BFS |
| 16 | Heurísticas | Meta y vecinos | h(meta)=0, h≥0 y consistencia por paso |
| 17 | Union-Find | Varias uniones | Componentes y representante correctos |
| 18 | Kruskal | Grafo ponderado pequeño | Peso mínimo y cantidad de aristas esperados |
| 19 | Prim | Empates de peso en el mismo grafo | Peso igual al de Kruskal |
| 20 | Datos | Mapa y escenarios publicados | Mínimos del grafo y coordenadas transitables |

Para cada algoritmo de rutas, revisen cada paso de la ruta y comparen el costo con el número de aristas. Incluyan también un caso desconectado para A*. No cuenten tests planeados como tests ejecutados.

Ejecución prevista cuando el código y el wrapper estén listos:

```powershell
.\mvnw.cmd test
```

Conserven la salida real de Maven como evidencia y actualicen el total declarado en el README y el reporte.
