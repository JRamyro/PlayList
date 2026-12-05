Playlist en Java: Lista de reproducción con listas enlazadas

Es proyecto simula una lista de reproducción musical en consola desde IntelliJ IDEA, usando una lista enlazada donde cada canción avanza o se acomoda como cuando se elabora un setlist para un viaje largo.

Proyecto

Cuando escuchas música no quieres que el sistema se trabe si borras el último tema o si metes una canción nueva justo después de la que está sonando, aquí se practica la declaración de nodos, punteros a cabeza y cola, inserciones en distintos puntos, búsquedas y eliminaciones con cuidado. 

Código

Las clases principales (utilizadas son Cancion.java, Nodo.java, ListaReproduccion.java y Main.java) junto con pom.xml. Cada una cumple su papel sin estorbarse: 
•	Cancion.java guarda id, titulo, artista y duracionSegundos con validaciones desde el arranque, además de dar formato de minutos y segundos para que no tengas que hacer cuentas mentales.
•	Nodo.java es el enlace humilde que lleva una canción y apunta al siguiente nodo, sosteniendo la cadena paso a paso.
•	ListaReproduccion.java maneja cabeza, cola y la canción actual, resolviendo inserciones al inicio, al final o entre nodos, búsquedas con posición, eliminaciones delicadas y el cálculo de duración acumulada.
•	Main.java reúne un menú interactivo en consola y una tanda de pruebas (CP-01 a CP-07) para verificar que todo responda como esperas.

Para ejecutarlo

•	Insertar temas: insertar una canción al inicio para oírla enseguida, o enviarla al final de la fila o meterla justo después de un id específico.
•	Buscar: Localizar por título o artista y ver en qué posición quedó dentro de la lista.
•	Eliminar: quitar por id o título cuidando lista vacía, un solo elemento, cabeza o cola.
•	Simular reproducción: pasar a la siguiente canción y revisar cuánto dura en total la lista acumulada.
