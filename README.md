# Búsqueda en una cuadrícula de almacén

> **Estado: preparación.** Esta copia sirve para organizar la carga inicial del repositorio. Aún hay que agregar el código Java, las pruebas, los datos y resultados reales. No declares pruebas aprobadas, resultados medidos ni una etiqueta `v1.0` hasta tener evidencia reproducible.

## Objetivo

Proyecto de Estructuras de Datos y Algoritmia que modela un almacén como una cuadrícula y compara BFS, DFS recursiva e iterativa, profundidad limitada, profundización iterativa, A* con Manhattan y euclidiana, Kruskal y Prim.

## Equipo y reparto propuesto

Confirmen los nombres y el reparto con ambos integrantes antes de entregar. La consigna pide que cada integrante implemente al menos una búsqueda no informada y un algoritmo voraz, revise el código de su compañero y pueda defender el proyecto.

- **Integrante 1, quien integra el código en GitHub:** modelo y lector de datos, BFS, profundidad limitada, Kruskal y Union-Find, heurística Manhattan; pruebas de esos componentes.
- **Integrante 2, quien coordina el video:** DFS recursiva e iterativa, profundización iterativa, Prim, heurística euclidiana; pruebas de esos componentes y coordinación de la grabación.
- **Trabajo compartido:** motor A*, integración, revisión cruzada, mediciones, CSV, gráficas, conclusiones y defensa. Cada integrante debe aportar commits propios; no reconstruyan ni inventen historial anterior.

## Estructura que debe quedar en GitHub

```text
pom.xml
mvnw.cmd
mvnw
.mvn/wrapper/
src/main/java/mx/edu/eda/proyecto/
  modelo/
  datos/
  busqueda/
  heuristicas/
  voraces/
  experimentos/
src/test/java/mx/edu/eda/proyecto/
data/
  FUENTES.md
  warehouse-10-20-10-2-1.map
  scen-random/warehouse-10-20-10-2-1-random-1.scen
results/
docs/
  USO_IA_Y_PROMPTS.md
  PLAN_DE_PRUEBAS.md
  enlace_video.md
  propuesta.docx
  reporte_tecnico.docx
README.md
.gitignore
```

Sube únicamente los datos y resultados que realmente estén presentes. `results/` debe contener los CSV y gráficas producidos por la ejecución final. El video puede estar en un enlace con permisos para el docente; no es necesario guardar un archivo pesado en GitHub.

## Compilación y pruebas

Cuando `pom.xml` y el wrapper existan, las instrucciones previstas para Windows son:

```powershell
.\mvnw.cmd test
.\mvnw.cmd package
.\mvnw.cmd exec:java "-Dexec.mainClass=mx.edu.eda.proyecto.App"
```

La entrega debe tener al menos 15 pruebas JUnit 5 con grafos pequeños y casos borde. Consulta `docs/PLAN_DE_PRUEBAS.md`. No escribas “29 pruebas aprobadas” hasta que el repositorio muestre la salida real de `mvnw.cmd test`.

## Datos, resultados y fuentes

El mapa previsto es `warehouse-10-20-10-2-1.map`, de Moving AI Lab. Registra en `data/FUENTES.md` el enlace, fecha de descarga, licencia y archivos incluidos. El proyecto usa movimientos ortogonales de costo 1; explica esta decisión porque los escenarios de Moving AI reportan costos de referencia con diagonales.

La medición final debe usar al menos 10 pares distintos y 30 repeticiones por algoritmo. Guarda ejecuciones individuales, resúmenes, gráficas y metodología. Indica que la estimación de memoria no equivale a leer el heap de la JVM.

## Video

En `docs/enlace_video.md` agrega el enlace al video de máximo 5 minutos y confirma que el docente tenga acceso. El video debe mostrar la aplicación funcionando, explicar el modelo y los algoritmos, ejecutar las pruebas y comentar los resultados reales.

## Uso de IA

Declara el uso de IA en `docs/USO_IA_Y_PROMPTS.md` y agrega los prompts utilizados. La consigna permite consulta y depuración; los algoritmos que entreguen deben ser propios y ambos integrantes deben poder explicarlos.

## Publicación

1. Crear el repositorio remoto y compartir acceso con el docente.
2. Agregar código, datos, pruebas, documentación y resultados verificados.
3. Ejecutar `mvnw.cmd test` y conservar evidencia de la salida.
4. Revisar el enlace del video y los documentos finales.
5. Crear la etiqueta `v1.0` solo después de validar la entrega y subirla al remoto.
