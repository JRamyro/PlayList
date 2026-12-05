import java.util.ArrayList;
import java.util.List;
/*Apunto a nodos inicio, alguna referencia o al final y lleva el conteo*/
public class ListaReproduccion {
    private Nodo cabeza;
    private Nodo cola;
    private Nodo actual;
    private int medida;
    private int duracionTotalSegundos;

    public ListaReproduccion() {
        this.cabeza = null;
        this.cola = null;
        this.actual = null;
        this.medida = 0;
        this.duracionTotalSegundos = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamano() {
        return medida;
    }

    public int getDuracionTotalSegundos() {
        return duracionTotalSegundos;
    }
/*calcula el tamaño de la canción y asegurando dos dígitos con ceros a la izquierda en minutos y segundos.*/
    public String getDuracionTotalFormateada() {
        int horas = duracionTotalSegundos / 3600;
        int minutos = (duracionTotalSegundos % 3600) / 60;
        int segundos = duracionTotalSegundos % 60;
        if (horas > 0) {
            return String.format("%d:%02d:%02d", horas, minutos, segundos);
        }
        return String.format("%d:%02d", minutos, segundos);
    }

    public Cancion getCancionActual() {
        return actual != null ? actual.getDato() : null;
    }

    // --- INSERCIÓN ---

    /* Inserta al inicio de la lista */
    public void insertarAlInicio(Cancion cancion) {
        validarCancionUnica(cancion);
        Nodo nuevo = new Nodo(cancion, cabeza);
        cabeza = nuevo;
        if (cola == null) {
            cola = nuevo;
        }
        if (actual == null) {
            actual = cabeza;
        }
        registrarInsercion(cancion);
    }

    /*Inserta al final de la lista*/
    public void insertarAlFinal(Cancion cancion) {
        validarCancionUnica(cancion);
        Nodo nuevo = new Nodo(cancion);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            actual = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            cola = nuevo;
        }
        registrarInsercion(cancion);
    }

    /*Inserta una canción inmediatamente después de la canción con id indicado
     Si el id corresponde a la cola, actualiza también la referencia cola*/
    public boolean insertarDespuesDeId(int idReferencia, Cancion nuevaCancion) {
        validarCancionUnica(nuevaCancion);
        Nodo cursor = cabeza;
        while (cursor != null && cursor.getDato().getId() != idReferencia) {
            cursor = cursor.getSiguiente();
        }
        if (cursor == null) {
            return false;
        }
        Nodo nuevo = new Nodo(nuevaCancion, cursor.getSiguiente());
        cursor.setSiguiente(nuevo);
        if (cursor == cola) {
            cola = nuevo;
        }
        registrarInsercion(nuevaCancion);
        return true;
    }

    /*Inserta en una posición base 0 (0 = inicio, medida = final)*/
    public void insertarEnPosicion(int posicion, Cancion cancion) {
        if (posicion < 0 || posicion > medida) {
            throw new IndexOutOfBoundsException("Posición fuera de rango: " + posicion);
        }
        if (posicion == 0) {
            insertarAlInicio(cancion);
            return;
        }
        if (posicion == medida) {
            insertarAlFinal(cancion);
            return;
        }
        validarCancionUnica(cancion);
        Nodo anterior = cabeza;
        for (int i = 0; i < posicion - 1; i++) {
            anterior = anterior.getSiguiente();
        }
        Nodo nuevo = new Nodo(cancion, anterior.getSiguiente());
        anterior.setSiguiente(nuevo);
        registrarInsercion(cancion);
    }

    private void registrarInsercion(Cancion cancion) {
        medida++;
        duracionTotalSegundos += cancion.getDuracionSegundos();
    }

    private void validarCancionUnica(Cancion cancion) {
        if (cancion == null) {
            throw new IllegalArgumentException("La canción no puede ser nula.");
        }
        if (buscarPorId(cancion.getId()) != null) {
            throw new IllegalArgumentException("Ya existe una canción con ID " + cancion.getId());
        }
    }

    /* BÚSQUEDA */

      /*realiza la busqueda de una canción por posicón o el nombre de la canción*/

    public record ResultadoBusqueda(int posicion, Cancion cancion) {
        @Override
        public String toString() {
            return String.format("Posición #%d -> %s", posicion, cancion);
        }
    }

    public Cancion buscarPorId(int id) {
        Nodo cursor = cabeza;
        while (cursor != null) {
            if (cursor.getDato().getId() == id) {
                return cursor.getDato();
            }
            cursor = cursor.getSiguiente();
        }
        return null;
    }

    public List<ResultadoBusqueda> buscarPorTitulo(String titulo) {
        List<ResultadoBusqueda> resultados = new ArrayList<>();
        if (titulo == null || titulo.isBlank()) return resultados;
        String filtro = titulo.trim().toLowerCase();

        Nodo cursor = cabeza;
        int pos = 0;
        while (cursor != null) {
            if (cursor.getDato().getTitulo().toLowerCase().contains(filtro)) {
                resultados.add(new ResultadoBusqueda(pos, cursor.getDato()));
            }
            cursor = cursor.getSiguiente();
            pos++;
        }
        return resultados;
    }

    public List<ResultadoBusqueda> buscarPorArtista(String artista) {
        List<ResultadoBusqueda> resultados = new ArrayList<>();
        if (artista == null || artista.isBlank()) return resultados;
        String filtro = artista.trim().toLowerCase();

        Nodo cursor = cabeza;
        int pos = 0;
        while (cursor != null) {
            if (cursor.getDato().getArtista().toLowerCase().contains(filtro)) {
                resultados.add(new ResultadoBusqueda(pos, cursor.getDato()));
            }
            cursor = cursor.getSiguiente();
            pos++;
        }
        return resultados;
    }

    /* ELIMINACIÓN*/

    /*Elimina una canción segun correspona al inicio por posición o al final*/

    public Cancion eliminarPorId(int id) {
        if (estaVacia()) {
            return null;
        }

        /*situación 1: único elemento en la lista*/
        if (cabeza == cola && cabeza.getDato().getId() == id) {
            Cancion eliminada = cabeza.getDato();
            cabeza = null;
            cola = null;
            actual = null;
            registrarEliminacion(eliminada);
            return eliminada;
        }

        /* situación 2: eliminar la cabeza*/
        if (cabeza.getDato().getId() == id) {
            Cancion eliminada = cabeza.getDato();
            Nodo nodoEliminado = cabeza;
            cabeza = cabeza.getSiguiente();
            if (actual == nodoEliminado) {
                actual = cabeza;
            }
            registrarEliminacion(eliminada);
            return eliminada;
        }

        /* situación 3: eliminar en medio o en la cola*/
        Nodo anterior = cabeza;
        Nodo objetivo = cabeza.getSiguiente();
        while (objetivo != null && objetivo.getDato().getId() != id) {
            anterior = objetivo;
            objetivo = objetivo.getSiguiente();
        }

        if (objetivo == null) {
            return null;
        }

        Cancion eliminada = objetivo.getDato();
        anterior.setSiguiente(objetivo.getSiguiente());
        if (objetivo == cola) {
            cola = anterior;
        }
        if (actual == objetivo) {
            actual = objetivo.getSiguiente() != null ? objetivo.getSiguiente() : cabeza;
        }
        registrarEliminacion(eliminada);
        return eliminada;
    }

    public Cancion eliminarPorTitulo(String titulo) {
        if (estaVacia() || titulo == null || titulo.isBlank()) {
            return null;
        }
        String filtro = titulo.trim().toLowerCase();
        Nodo cursor = cabeza;
        while (cursor != null) {
            if (cursor.getDato().getTitulo().toLowerCase().equals(filtro)) {
                return eliminarPorId(cursor.getDato().getId());
            }
            cursor = cursor.getSiguiente();
        }
        return null;
    }

    private void registrarEliminacion(Cancion cancion) {
        medida--;
        duracionTotalSegundos -= cancion.getDuracionSegundos();
    }

    /* SIMULACIÓN Y RECORRIDO*/

    /*Avanza a la siguiente canción, si estaba en la cola, vuelve a la cabeza*/
    public Cancion avanzarSiguiente() {
        if (estaVacia()) {
            actual = null;
            return null;
        }
        if (actual == null || actual.getSiguiente() == null) {
            actual = cabeza;
        } else {
            actual = actual.getSiguiente();
        }
        return actual.getDato();
    }

    public List<String> obtenerResumenLista() {
        List<String> lineas = new ArrayList<>();
        Nodo cursor = cabeza;
        int idx = 0;
        while (cursor != null) {
            String marcador = (cursor == actual) ? " [REPRODUCIENDO]" : "";
            String extremo = "";
            if (cursor == cabeza && cursor == cola) extremo = " (CABEZA/COLA)";
            else if (cursor == cabeza) extremo = " (CABEZA)";
            else if (cursor == cola) extremo = " (COLA)";

            lineas.add(String.format("  %d. %s%s%s", idx, cursor.getDato(), extremo, marcador));
            cursor = cursor.getSiguiente();
            idx++;
        }
        return lineas;
    }
}