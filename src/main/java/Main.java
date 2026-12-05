import java.util.List;
import java.util.Scanner;

public class Main {
/* ejecuta un conjunto de pruebas predefinidas antes de iniciar la interacción con el usuario*/
    public static void main(String[] args) {
        ejecutarPruebasDocumentadas();

        ListaReproduccion lista = cargarPlaylistInicial();
        try (Scanner scanner = new Scanner(System.in)) {
            int opcion;
            do {
                imprimirMenu(lista);
                opcion = leerEntero(scanner, "Elige una opción: ");

                switch (opcion) {
                    case 1 -> mostrarLista(lista);
                    case 2 -> insertarInicioUI(scanner, lista);
                    case 3 -> insertarFinalUI(scanner, lista);
                    case 4 -> insertarEntreNodosUI(scanner, lista);
                    case 5 -> buscarUI(scanner, lista);
                    case 6 -> eliminarUI(scanner, lista);
                    case 7 -> avanzarCancionUI(lista);
                    case 8 -> mostrarDuracionTotalUI(lista);
                    case 0 -> System.out.println("Saliendo del reproductor...");
                    default -> System.out.println("Opción no válida.");
                }
            } while (opcion != 0);
        }
    }

    private static ListaReproduccion cargarPlaylistInicial() {
        ListaReproduccion lista = new ListaReproduccion();
        lista.insertarAlFinal(new Cancion(1, "Loco", "AF", 243));
        lista.insertarAlFinal(new Cancion(2, "Nube Viajera", "AF", 203));
        lista.insertarAlFinal(new Cancion(3, "Viejo", "AF", 200));
        return lista;
    }

    private static void imprimirMenu(ListaReproduccion lista) {
        System.out.println("\n================ LISTA DE REPRODUCCIÓN ================");
        Cancion actual = lista.getCancionActual();
        System.out.println("Actual: " + (actual != null ? actual : "Ninguna (lista vacía)"));
        System.out.printf("Canciones: %d | Duración total: %s (%d s)%n",
                lista.getTamano(), lista.getDuracionTotalFormateada(), lista.getDuracionTotalSegundos());
        System.out.println("--------------------------------------------------------");
        System.out.println("1. Ver lista completa (Cabeza / Cola)");
        System.out.println("2. Insertar al inicio (Reproducir siguiente)");
        System.out.println("3. Insertar al final (Agregar a la cola)");
        System.out.println("4. Insertar después de una canción (entre nodos)");
        System.out.println("5. Buscar por título o artista");
        System.out.println("6. Eliminar por ID o título");
        System.out.println("7. Avanzar a la siguiente canción");
        System.out.println("8. Mostrar duración total acumulada");
        System.out.println("0. Salir");
    }

    private static void mostrarLista(ListaReproduccion lista) {
        if (lista.estaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }
        for (String linea : lista.obtenerResumenLista()) {
            System.out.println(linea);
        }
    }

    private static void insertarInicioUI(Scanner scanner, ListaReproduccion lista) {
        try {
            Cancion c = leerCancion(scanner);
            lista.insertarAlInicio(c);
            System.out.println("Insertada al inicio: " + c);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void insertarFinalUI(Scanner scanner, ListaReproduccion lista) {
        try {
            Cancion c = leerCancion(scanner);
            lista.insertarAlFinal(c);
            System.out.println("Agregada a la cola: " + c);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void insertarEntreNodosUI(Scanner scanner, ListaReproduccion lista) {
        int idRef = leerEntero(scanner, "ID de la canción después de la cual insertar: ");
        try {
            Cancion c = leerCancion(scanner);
            if (lista.insertarDespuesDeId(idRef, c)) {
                System.out.println("Insertada después del ID " + idRef + ": " + c);
            } else {
                System.out.println("No se encontró una canción con ID " + idRef);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void buscarUI(Scanner scanner, ListaReproduccion lista) {
        System.out.println("Buscar por: 1) Título  2) Artista");
        int tipo = leerEntero(scanner, "Selección: ");
        System.out.print("Texto a buscar: ");
        String texto = scanner.nextLine();

        List<ListaReproduccion.ResultadoBusqueda> resultados = (tipo == 2)
                ? lista.buscarPorArtista(texto)
                : lista.buscarPorTitulo(texto);

        if (resultados.isEmpty()) {
            System.out.println("Sin coincidencias.");
        } else {
            resultados.forEach(System.out::println);
        }
    }

    private static void eliminarUI(Scanner scanner, ListaReproduccion lista) {
        System.out.println("Eliminar por: 1) ID  2) Título");
        int tipo = leerEntero(scanner, "Selección: ");
        Cancion eliminada;
        if (tipo == 2) {
            System.out.print("Título exacto: ");
            eliminada = lista.eliminarPorTitulo(scanner.nextLine());
        } else {
            int id = leerEntero(scanner, "ID de la canción: ");
            eliminada = lista.eliminarPorId(id);
        }
        System.out.println(eliminada != null
                ? "Eliminada: " + eliminada
                : "No se encontró la canción o la lista estaba vacía.");
    }

    private static void avanzarCancionUI(ListaReproduccion lista) {
        Cancion siguiente = lista.avanzarSiguiente();
        System.out.println(siguiente != null
                ? "Reproduciendo ahora: " + siguiente
                : "La lista está vacía.");
    }

    private static void mostrarDuracionTotalUI(ListaReproduccion lista) {
        System.out.printf("Duración total acumulada: %s (%d segundos)%n",
                lista.getDuracionTotalFormateada(), lista.getDuracionTotalSegundos());
    }

    private static Cancion leerCancion(Scanner scanner) {
        int id = leerEntero(scanner, "ID numérico: ");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Artista: ");
        String artista = scanner.nextLine();
        int duracion = leerEntero(scanner, "Duración en segundos: ");
        return new Cancion(id, titulo, artista, duracion);
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número entero válido.");
            }
        }
    }

    /*CASOS DE PRUEBA DOCUMENTADOS */

    private static void ejecutarPruebasDocumentadas() {
        ListaReproduccion p = new ListaReproduccion();

        /*01: Lista vacía y eliminación sobre lista vacía*/
        assert p.estaVacia() && p.getTamano() == 0 && p.getDuracionTotalSegundos() == 0;
        assert p.eliminarPorId(99) == null;
        assert p.avanzarSiguiente() == null;

        /*02: Inserción en lista vacía actualiza cabeza y cola*/
        Cancion c1 = new Cancion(10, "Starlight", "Muse", 240);
        p.insertarAlFinal(c1);
        assert p.getTamano() == 1;
        assert p.getCancionActual().equals(c1);
        assert p.getDuracionTotalSegundos() == 240;

        /*03: Eliminación del único elemento deja cabeza y cola en null*/
        assert p.eliminarPorId(10).equals(c1);
        assert p.estaVacia() && p.getTamano() == 0 && p.getDuracionTotalSegundos() == 0;

        /*04: Inserción al inicio, al final y entre nodos*/
        p.insertarAlFinal(new Cancion(1, "Song A", "Artista 1", 100));
        p.insertarAlFinal(new Cancion(2, "Song B", "Artista 2", 150));
        p.insertarAlInicio(new Cancion(0, "Intro", "Artista 0", 60));
        assert p.insertarDespuesDeId(1, new Cancion(3, "Interlude", "Artista 1", 90));
        /*Orden esperado: [0: Intro, 1: Song A, 3: Interlude, 2: Song B], total = 400s*/
        assert p.getTamano() == 4;
        assert p.getDuracionTotalSegundos() == 400;

        /*05: Búsqueda por título y artista con posición correcta*/
        List<ListaReproduccion.ResultadoBusqueda> busq = p.buscarPorArtista("Artista 1");
        assert busq.size() == 2;
        assert busq.get(0).posicion() == 1;
        assert busq.get(1).posicion() == 2;

        /*06: Eliminación de cabeza y de cola actualiza punteros y duración*/
        assert p.eliminarPorId(0).getId() == 0;
        assert p.eliminarPorId(2).getId() == 2;
        assert p.getTamano() == 2;
        assert p.getDuracionTotalSegundos() == 190;

        /*/07: Simulación de avance cíclico de reproducción*/
        p.avanzarSiguiente();
        assert p.getCancionActual().getId() == 3;
        p.avanzarSiguiente();
        assert p.getCancionActual().getId() == 1;

        System.out.println("[OK] Todos los casos de prueba (01 a 07) pasaron correctamente.");
    }
}