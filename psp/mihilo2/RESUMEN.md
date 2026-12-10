# MiHilo2: Sistema Modular de Java y Dependencias (`module-info.java`)

## Resumen general
Esta carpeta contiene un proyecto base de Eclipse configurado con el sistema de módulos de Java (JPMS). Ejemplifica directamente el problema técnico documentado en el *Boletín 1 (Ejercicio 2)*, donde se explica la incompatibilidad al intentar heredar de clases gráficas (`java.awt.Frame`) dentro de un módulo sin declarar las dependencias necesarias.

## Inventario de archivos

- `src/module-info.java`: Descriptor de módulo de Java que declara el módulo `mijilo` vacío (`module mijilo { }`).
- `bin/module-info.class`: Archivo binario compilado correspondiente a la definición del módulo.
- `.project`, `.classpath`, `.settings/`: Metadatos del entorno Eclipse para el sistema de construcción y dependencias.

## Conceptos clave extraídos de los PDF

- **El aviso del Boletín 1 (Ejercicio 2)**:
  - Enunciado del PDF: *"Modifica el ejercicio anterior para que los hilos hereden de la clase java.awt.Frame. Nota: Borra el archivo modules-info.java que crea Eclipse automáticamente para que no te de un error al heredar de la clase java.awt.Frame"*.
- **Causa técnica del error en la estructura modular**:
  - Desde Java 9, si existe `module-info.java`, el compilador encapsula todas las librerías estándar.
  - El paquete `java.awt` pertenece al módulo `java.desktop`.
  - Si `module-info.java` no incluye la directiva `requires java.desktop;`, Java rechaza la importación de `java.awt.Frame` arrojando un error de paquete inaccesible.
  - Eliminar el archivo `module-info.java` devuelve el proyecto al modelo de *classpath* clásico no modular, permitiendo compilar sin configuraciones extra.

## Análisis de la Estructura de Datos y Errores en el Código

1. **Módulo incompleto para interfaces gráficas**:
   - Si se desea mantener el módulo sin borrarlo, el archivo `module-info.java` debería contener:
     ```java
     module mijilo {
         requires java.desktop;
     }
     ```
   - Al estar vacío, bloquea cualquier clase de interfaz de usuario de AWT o Swing.
