# MiHilo: Ciclo de Vida del Hilo, Prioridades y Competencia (`synchronized`)

## Resumen general
Este bloque cubre toda la base teórica y práctica de la programación de hilos en Java. Abarca el ciclo de vida completo de un hilo (estados *New, Runnable, Not Runnable y Dead*), las dos formas de crearlos (`Thread` frente a `Runnable`), el uso de `yield()` y prioridades, y cómo resolver la sincronización por **competencia** (recursos compartidos y condiciones de carrera) mediante cerrojos `synchronized`.

## Inventario de archivos

- `src/ejercicio1y2/hola.java`: Tarea que implementa `Runnable` y extiende de `java.awt.Frame`. Demuestra cómo `Runnable` permite heredar de otra clase base gráfica. Imprime "hola" o "Adios" según el parámetro recibido.
- `src/ejercicio1y2/saludador.java`: Hilo equivalente implementado mediante `extends Thread`. Imprime "hola" o "Adios" alternando en pantalla.
- `src/ejercicio1y2/main.java`: Clase principal que lanza ambos enfoques (`Thread` y `Runnable`) usando `start()`.
- `src/ejercicio3/array.java`: Implementación del Ejercicio 3 del Boletín 1. Guarda 5 hilos en un `ArrayList<Hilo>`, cada uno con un identificador y una pausa aleatoria (`500` a `10.000` ms). El hilo principal avisa que ha terminado mientras los demás siguen durmiendo.
- `src/ejercicio4/Exercise04_ThreadPriorities.java`: Código para analizar el planificador (*scheduler*). Prueba el impacto de `Thread.yield()` y las prioridades (`setPriority()`, `MAX_PRIORITY`, `MIN_PRIORITY`) en la alternancia de hilos en la CPU.
- `src/hilosIndependientes/primerhilo.java`: Hilo independiente que cuenta del 1 al 5.
- `src/hilosIndependientes/segundohilo.java`: Hilo independiente que recorre caracteres de la 'a' a la 'e'.
- `src/hilosIndependientes/tercerhilo.java`: Hilo independiente que imprime cadenas compuestas ("algo1" a "algo5").
- `src/syncronyce/cuenta.java`: Simulación de sincronización por **competencia**. Dos hilos (`Ingresador` y `Retirador`) operan sobre un saldo estático compartido. El uso de `synchronized(cuenta.class)` evita condiciones de carrera.
- `src/syncronyce/principal.java`: Demostración clásica de exclusión mutua. Dos hilos incrementan un contador 100.000 veces cada uno dentro de `synchronized(principal.class)`. Al final, el contador muestra exactamente 200.000 gracias a la sincronización.
- `src/varianteEjercicio3/main.java`: Coordinador de una carrera con 3 hilos competidores, asegurando la llegada con `join()`.
- `src/varianteEjercicio3/trabajador.java`: Hilo corredor que da 10 vueltas con pausas aleatorias de 100 a 500 ms por vuelta.
- `bin/**/*.class`: Archivos binarios compilados de cada subpaquete.
- `.project`, `.classpath`, `.settings/`: Configuración del proyecto Eclipse.

## Conceptos clave extraídos de los PDF

- **¿Qué es un Hilo? (Teoría 2.1)**:
  - Es la secuencia más pequeña de instrucciones programadas gestionada de forma independiente por el procesador.
  - Varios hilos dentro de un mismo proceso **comparten recursos y memoria**. Los procesos distintos **no comparten recursos**.
- **Estados de un Hilo (Ciclo de Vida)**:
  1. **New Thread**: Creado con `new Thread()`. Solo se puede llamar a `start()` o `stop()`. Llamar a otro método lanza `IllegalThreadStateException`.
  2. **Runnable**: El hilo está listo para ejecutarse en la CPU cuando el *scheduler* (planificador) le dé turno. Puede volver a ceder el turno voluntariamente con `yield()`.
  3. **Not Runnable** (Bloqueado / Dormido): Entra por `sleep()`, `wait()`, `suspend()` o bloqueos de E/S. Vuelve a *Runnable* cuando expira el tiempo, finaliza la E/S o se recibe `notify()` / `notifyAll()`.
  4. **Dead**: Cuando el método `run()` finaliza o se invoca `stop()`. Un hilo muerto no puede reiniciarse.
- **Sincronización por Competencia y Condición de Carrera (Teoría 2.2)**:
  - Ocurre cuando dos o más hilos acceden a la vez a un recurso compartido (por ejemplo, el `saldo` o el `contador`).
  - Sin `synchronized`, se produce una condición de carrera (*race condition*): las operaciones de lectura y escritura se pisan y el resultado final queda corrupto.
  - La directiva `synchronized(objeto)` crea un monitor o cerrojo: solo un hilo puede ejecutar ese fragmento a la vez.
- **`Thread` frente a `Runnable`**:
  - `extends Thread`: Vincula la clase al ciclo de vida del hilo. Impide heredar de cualquier otra clase.
  - `implements Runnable`: Desacopla la lógica de negocio del hilo. Permite herencia múltiple de interfaces y heredar de clases existentes (como `Frame`).

## Análisis de la Estructura de Datos y Errores en el Código

1. **Uso de estructuras de datos en `ejercicio3/array.java`**:
   - Se utilizó `List<Hilo> multihilos = new ArrayList<Hilo>()`. Los hilos se instancian manualmente uno por uno (`h1..h5`) y luego se añaden a la lista. La forma más limpia y robusta es usar un bucle `for` para crear y almacenar los hilos directamente (`for (int i = 0; i < 5; i++) multihilos.add(new Hilo(i));`).
2. **Métodos obsoletos en diagramas teóricos**:
   - El PDF menciona métodos como `stop()` y `suspend()`. En Java moderno están formalmente obsoletos (*deprecated*) por causar bloqueos irreversibles (*deadlocks*); se debe dejar que `run()` termine de manera natural o mediante banderas booleanas de interrupción.
