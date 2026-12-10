# Respuestas a las preguntas del proyecto

## Pregunta 1 (Hito 3)
**¿Por qué la key de cada tarjeta es `r.id` y no el índice del `map()`? Piensa en qué le pasa a la posición de cada receta cuando hagamos el filtro del Hito 4.**

Porque `r.id` identifica a cada receta de forma única, estable y permanente. El índice del `map()` solo indica la posición en el array en ese momento concreto. 

Al filtrar por categorías (como en el Hito 4), las recetas cambian de posición en el array resultante (`visibles`). Si usáramos el índice, una misma receta tendría un índice diferente según el filtro aplicado, y recetas distintas compartirían el mismo índice entre renders. React usa la `key` para reconocer la identidad de cada elemento en la lista; si usamos `r.id`, React sabe exactamente qué tarjeta es cada una sin importar cómo se filtre u ordene la lista.

---

## Pregunta 2 (Hito 5)
**Prueba a escribir `onClick={handleListaCompra()}`. ¿Qué pasa al cargar la página? ¿Y al pulsar el botón? ¿Por qué en el filtro hace falta `() => onCambiar(cat)` y no basta con `onCambiar(cat)`?**

1. **Al cargar la página:** Si escribimos `onClick={handleListaCompra()}` con paréntesis, la función se invoca inmediatamente durante la fase de renderizado de la tarjeta, por lo que el `alert` se muestra nada más cargar la página sin que el usuario haya hecho clic.
2. **Al pulsar el botón:** No ocurre nada (o falla), ya que a la propiedad `onClick` se le asigna el valor que devuelve la función al ejecutarse (que es `undefined`), en lugar de la referencia a la función.
3. **Por qué hace falta `() => onCambiar(cat)`:** Porque necesitamos pasarle un argumento (`cat`) a la función. Si escribiéramos directamente `onClick={onCambiar(cat)}`, se ejecutaría de inmediato durante el render. Al envolverla en una función flecha `() => onCambiar(cat)`, le pasamos a React una función que solo se ejecutará cuando ocurra el evento `click`, recibiendo en ese momento el argumento `cat`. Si pusiéramos solo `onClick={onCambiar}`, React le pasaría el objeto de evento sintético del navegador (`event`) en vez de la categoría.

---

## Pregunta 3 (Hito 6)
**¿Por qué no funcionaba con `let categoria`? Da los dos motivos que explica la guía.**

1. **Las variables locales no persisten entre renders:** Cada vez que React vuelve a renderizar un componente, ejecuta la función desde el principio y reinicia las variables locales a su valor inicial.
2. **Los cambios en variables locales no desencadenan renders:** Modificar una variable local no le avisa a React de que debe volver a pintar la interfaz con el nuevo valor. Para conservar datos entre renders y provocar una nueva renderización al cambiar, es necesario usar el estado (`useState`).

---

## Pregunta 4 (Hito 6)
**Explica el resultado del experimento 6.5.**

Al filtrar por "Postres", la tarjeta de la "Ensalada valenciana" se elimina del árbol de componentes (se desmonta del DOM). Al volver a seleccionar "Todas", React vuelve a montar el componente desde cero con su estado inicial (`favorita: false` y las raciones iniciales de la receta). Como el estado reside en la instancia del componente y esta fue destruida al salir de la pantalla, la memoria local del componente se pierde.

---

## Pregunta 5 (Hito 7)
**¿Por qué la receta que llega de la API hay que guardarla en el estado y no en una variable normal? ¿Para qué sirven `cargando` y `error`?**

1. **Guardar en el estado:** La llamada a la API (`fetch`) es asíncrona y tarda un tiempo. Al guardarla en una variable de estado con su correspondiente setter, le indicamos a React que vuelva a renderizar el componente una vez que los datos han llegado, actualizando la vista para mostrar la nueva receta.
2. **`cargando`:** Sirve para dar feedback visual al usuario mientras se espera la respuesta del servidor (mostrando un spinner o texto "Buscando…") y deshabilitar el botón para evitar peticiones repetidas.
3. **`error`:** Sirve para capturar posibles fallos en la petición (por ejemplo, sin conexión o fallo de la API) y mostrar un mensaje explicativo al usuario en lugar de dejar la pantalla en blanco o romper la aplicación.
