# Boletín 2: Sincronización de Hilos por Cooperación (`join`)

## Resumen general
Este bloque se centra en la **sincronización por cooperación**, donde un hilo (el principal o `main`) debe esperar obligatoriamente a que otro hilo termine su trabajo para poder continuar y leer sus resultados. Sin `join()`, el programa corre a ciegas y muestra ceros o resultados vacíos; con `join()`, une los flujos concurrentes de forma ordenada.

## Inventario de archivos

- `src/defaul/Ejercicio01.java`: Clase principal que arranca el hilo sumador (`Sumador`), ejecuta `hilo.join()` para esperar a que termine, y muestra el resultado acumulado (15). Corresponde al Ejercicio 1 del Boletín 2 y al caso de estudio de la diapositiva 11 de *2.2. Sincronización de hilos*.
- `src/defaul/Sumador.java`: Hilo trabajador que hereda de `Thread`. Acumula la suma de los números del 1 al 5 pausando 300 ms en cada paso (`Thread.sleep(300)`). Guarda el total en la variable `resultado` accesible vía `getResultado()`.
- `src/defaul/Vector.java`: Intento de implementación del Ejercicio 2 del Boletín 2 para calcular la suma y la media de un vector.
- `bin/defaul/*.class`: Archivos compilados en bytecode de las clases del paquete.
- `.project`, `.classpath`, `.settings/`: Archivos de configuración y metadatos de Eclipse IDE.
- `.gitignore`: Reglas para ignorar temporales en el repositorio.

## Conceptos clave extraídos de los PDF

- **Los dos tipos de sincronización (Teoría 2.2)**:
  1. **Cooperación**: El hilo A debe esperar a que el hilo B termine una tarea antes de continuar. Es exactamente lo que hace `join()` en este boletín.
  2. **Competencia**: Dos o más hilos compiten por acceder a un mismo recurso compartido al mismo tiempo (requiere `synchronized` y exclusión mutua).
- **El método `join()` (Unir flujos)**:
  - `start()` bifurca la ejecución para que el hilo corra por separado de forma concurrente.
  - `join()` reúne los caminos: bloquea al hilo invocador hasta que el hilo objetivo muere (alcanza el estado *Dead*).
- **¿Qué pasa si NO pones `join()`?**:
  - El hilo principal no espera. Consulta `getResultado()` inmediatamente después de `start()` y lee `0` porque el hilo sumador todavía está durmiendo en su primera iteración.
- **¿Qué pasa si llamas a `hilo.run()` en vez de `hilo.start()`?**:
  - No se crea ningún hilo nuevo en el sistema operativo. `run()` se ejecuta como un método ordinario dentro del hilo `main`. Hay sincronismo forzado, pero se pierde todo el paralelismo.
- **Regla de oro al sincronizar varios hilos**:
  - Primero se arrancan todos: `h1.start(); h2.start();`
  - Después se espera a todos: `h1.join(); h2.join();`
  - Si haces `start()` y `join()` alternados (`h1.start(); h1.join(); h2.start(); ...`), los obligas a ejecutarse en serie y tardarán el doble o el triple de tiempo.

## Análisis de la Estructura de Datos y Errores en el Código

1. **Estructura de datos incorrecta en `Vector.java`**:
   - **Requisito del PDF**: El PDF pide explícitamente: *"atributos privados datos (array de enteros `int[]`), nombre, tamanyo, suma y media"*.
   - **Error en el código**: Se declaró `private List<Integer> datos = new ArrayList<Integer>()` en lugar de un array nativo (`int[] datos = new int[tamanyo];`).
2. **Clase `Vector.java` incompleta**:
   - Falta heredar de `Thread` (`public class Vector extends Thread`).
   - No tiene implementado el método `run()` para recorrer el vector, imprimir `nombre: posicion`, acumular la suma y calcular la media.
   - Faltan los métodos `getSuma()` y `getMedia()`.
   - Falta la clase principal del Ejercicio 2 que instancie los vectores `a` (tamaño 3) y `b` (tamaño 5) para comparar la ejecución con y sin `join()`.
