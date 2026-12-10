# Práctica 1: Creación de Hilos en Java (Tarea Entregable)

## Resumen general
Esta práctica entregable implementa los conceptos fundamentales del ciclo de vida y arranque de hilos en Java. Cubre la creación mediante la interfaz `Runnable`, la diferencia crítica entre invocar `start()` e invocar `run()`, la gestión concurrente en arrays (carrera de caballos) y el comportamiento del procesador al lanzar múltiples hilos simultáneos (tablas de multiplicar).

## Inventario de archivos

- `src/boletin/ejercicio1.java`: Implementación del **Ejercicio 1 (Contadores)**. Define `MyThread` implementando `Runnable`. Arranca 3 hilos concurrentes que cuentan hasta 5, 10 y 15 respectivamente mediante `th1.start()`, `th2.start()` y `th3.start()`.
- `src/boletin/ejercicio2.java`: Implementación del **Ejercicio 2 (start() frente a run())**. Hereda de `Thread`. Demuestra la ejecución secuencial directa al llamar a `run()` sobre el hilo principal.
- `src/boletin/ejercicio3.java`: Implementación del **Ejercicio 3 (Carrera de caballos)**. Modela `Caballo extends Thread`. Almacena 5 caballos en un array `Caballo[]`, lanzándolos a la vez. Cada uno avanza entre 1 y 10 m y duerme entre 100 y 500 ms hasta la meta de 100 m.
- `src/boletin/ejercicio4.java`: Implementación del **Ejercicio 4 (Tablas de multiplicar)**. Modela `TablaDeMultiplicar extends Thread`. Lanza 10 hilos simultáneos (tablas del 1 al 10), provocando salidas entrelazadas en consola por el intercalado de turnos en el planificador.
- `bin/boletin/*.class`: Archivos binarios compilados en bytecode.
- `.project`, `.classpath`, `.settings/`: Archivos de configuración de Eclipse.
- `.gitignore`: Configuración de exclusiones de control de versiones.

## Conceptos clave extraídos de los PDF

- **Interfaz `Runnable` frente a `Thread` (Teoría 2.1)**:
  - En el ejercicio 1 es un requisito estricto implementar `Runnable`. Se crea la instancia de la tarea y se envuelve en `new Thread(tarea).start()`.
- **Comportamiento y ciclo de vida de `start()` frente a `run()`**:
  - `hilo.run()`: Es una llamada a un método ordinario. Se ejecuta dentro del hilo actual (`main`) de forma síncrona y bloqueante.
  - `hilo.start()`: Solicita al sistema operativo la creación de un nuevo hilo independiente (transición de *New Thread* a *Runnable*).
- **Llamar dos veces a `start()` sobre el mismo objeto**:
  - Provoca un error en tiempo de ejecución: `IllegalThreadStateException`. Un hilo solo puede arrancarse una vez en toda su vida útil.
- **Identificación de hilos**:
  - `Thread.currentThread().getName()` permite consultar el nombre del hilo en ejecución (`main`, `Thread-0`, etc.).
  - `setName("Nombre")` permite asignar nombres descriptivos a los trabajadores.

## Análisis de la Estructura de Datos y Errores en el Código

1. **Rango numérico en `ejercicio1.java`**:
   - **Requisito del PDF**: Imprimir los números del 1 al N (`1..5`, `1..10`, `1..15`).
   - **Error en el código**: El bucle se programó como `for(int i = 0; i < numero; i++)`, imprimiendo desde `0` hasta `N-1`.
   - **Solución correcta**: `for (int i = 1; i <= numero; i++)`.
2. **Falta de cumplimiento de los requisitos del Ejercicio 2 en `ejercicio2.java`**:
   - **Requisito del PDF**:
     1. Obtener el nombre del hilo con `Thread.currentThread().getName()`.
     2. Asignar el nombre `"Trabajador"` con `setName()` y llamar a `start()`.
     3. Imprimir el nombre del hilo principal (`main`).
   - **Error en el código**: El archivo contiene una copia modificada del contador del ejercicio 1 y solo llama a `t1.run(); t2.run(); t3.run();`. No utiliza `setName()`, no consulta los nombres de los hilos ni realiza la prueba con `start()`.
3. **Estructura de datos en `ejercicio4.java`**:
   - Se crearon 10 variables sueltas (`t1`, `t2`, ..., `t10`) en lugar de usar una estructura de array (`TablaDeMultiplicar[] tablas = new TablaDeMultiplicar[10];`) con bucles para instanciar y arrancar.
