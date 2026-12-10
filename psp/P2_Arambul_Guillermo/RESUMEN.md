# Práctica 2: Sincronización de Hilos con `join()` (Tarea Entregable)

## Resumen general
Esta práctica profundiza en la **sincronización por cooperación** mediante el uso del método `join()`. Cubre la espera de tareas paralelas (descargas concurrentes), la partición de estructuras de datos masivas (arrays divididos entre hilos para sumar cuadrantes), el cálculo de estadísticas paralelas y la medición rigurosa de tiempos de ejecución (`System.currentTimeMillis()`) en una carrera de caracoles.

## Inventario de archivos

- `src/boletin/descarga.java`: Hilo que simula la descarga de archivos mediante `Thread.sleep()` (Archivo 1: 3000 ms, Archivo 2: 2000 ms, Archivo 3: 4000 ms).
- `src/boletin/Ejercicio01.java`: Resuelve el **Ejercicio 1 (Descarga simulada de archivos)**. Arranca los 3 hilos concurrentemente con `start()` y espera a que todos finalicen usando `join()` antes de emitir el mensaje final.
- `src/boletin/SumaArray.java`: Hilo para particionamiento de arrays. Procesa un bloque de 25 posiciones del array compartido según su id de cuadrante (0 a 24, 25 a 49, 50 a 74, 75 a 99) y calcula su suma parcial.
- `src/boletin/Ejercicio02.java`: Resuelve el **Ejercicio 2 (Procesamiento de datos por partes)**. Crea el array de 100 enteros, asigna las porciones a 4 hilos `SumaArray`, arranca en paralelo y espera con `join()`.
- `src/boletin/calcular.java`: Hilo multipropósito para el **Ejercicio 3 (Cálculo de estadísticas)** sobre un array de 1000 enteros aleatorios.
- `src/boletin/Ejercicio03.java`: Clase principal del Ejercicio 3. Genera el array de 1000 números y lanza 4 hilos `calcular` para procesar estadísticas en paralelo con `join()`.
- `src/boletin/Ejercicio04.java`: Archivo de plantilla para el **Ejercicio 4 (El error de llamar a run() y el join() mal colocado)**.
- `src/boletin/Ejercicio05.java`: Implementación completa del **Ejercicio 5 (Carrera de caracoles)**. 5 hilos `Caracol` avanzan de 1 a 10 m cada 100 ms hasta la meta (100 m). Cada hilo registra su `tiempoLlegada` con `System.currentTimeMillis()` y el hilo principal espera con `join()` para calcular y mostrar los tiempos totales.
- `bin/boletin/*.class`: Archivos binarios compilados de todas las clases.
- `.project`, `.classpath`, `.settings/`: Configuración del proyecto Eclipse.
- `.gitignore`: Exclusiones para control de versiones.

## Conceptos clave extraídos de los PDF

- **Sincronización por Cooperación (Teoría 2.2)**:
  - Se da cuando el hilo principal necesita esperar obligatoriamente a que los hilos de trabajo completen sus cálculos para poder consolidar datos o mostrar estadísticas.
- **Diferencia de rendimiento (Ejercicio 4 del PDF)**:
  - **Versión A (llamada a `run()`)**: No hay hilos nuevos. Se ejecuta secuencialmente en el hilo principal (~6 segundos en total).
  - **Versión B (`start()` seguido inmediatamente de `join()`)**: `h1.start(); h1.join(); h2.start(); ...` -> Obliga a la ejecución en serie (~6 segundos en total).
  - **Versión C (todos `start()` y luego todos `join()`)**: `h1.start(); h2.start(); ... h1.join(); h2.join(); ...` -> Verdadera ejecución paralela (~2 segundos en total).
- **Partición de Estructuras de Datos (*Data Partitioning*)**:
  - Pasar un array común a múltiples hilos para que cada uno trabaje exclusivamente sobre un rango de índices disjointos permite paralelismo seguro sin necesidad de sincronizar por competencia (no hay colisiones de escritura).

## Análisis de la Estructura de Datos y Errores en el Código

1. **Errores críticos de indexación en `calcular.java` (Ejercicio 3)**:
   - **Error en la suma (id == 2)**:
     ```java
     // CÓDIGO ACTUAL CON BUG (Línea 55):
     sumador = sumador + numeros[1]; // ¡Suma siempre la casilla 1 en vez de la casilla i!
     // CORRECCIÓN:
     sumador = sumador + numeros[i];
     ```
   - **Error en pares (id == 3)**:
     ```java
     // CÓDIGO ACTUAL CON BUG (Línea 65):
     if (numeros[1] % 2 == 0) // ¡Comprueba siempre la casilla 1 en vez de numeros[i]!
     // Además, el PDF pide la CANTIDAD de pares, no la suma de los números pares:
     // CORRECCIÓN:
     if (numeros[i] % 2 == 0) { cantidadPares++; }
     ```
2. **Omisión de la suma total en `Ejercicio02.java`**:
   - **Requisito del PDF**: Puntos 3 y 4: *"Después debe sumar los cuatro resultados parciales y mostrar la suma total"*.
   - **Error en el código**: Se muestran las sumas de cada cuarto por separado, pero nunca se suman entre sí para mostrar el resultado global (que para números del 0 al 99 debe ser 4950).
3. **Ejercicio 4 sin implementar (`Ejercicio04.java`)**:
   - La clase `Ejercicio04.java` está vacía. No contiene las tres versiones solicitadas para medir tiempos ni las explicaciones teóricas requeridas.
4. **Erratas en mensajes de consola (`descarga.java`)**:
   - En el `else` de `descarga.java` (línea 35) se imprime: `"voy a descargar el archivo 4 y voy a tardar 4000ms"`, cuando según el enunciado se trata del archivo 3.
