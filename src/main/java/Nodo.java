public class Nodo {
    private Cancion dato;
    private Nodo siguiente;
    /* guarda la canción contenida en el nodo y apunta al siguiente nodo en la secuencia (o a null si es el último)*/
    public Nodo(Cancion dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    /*crea un nodo con una canción y establece siguiente en null por defecto*/
    public Nodo(Cancion dato, Nodo siguiente) {
        this.dato = dato;
        this.siguiente = siguiente;
    }
/*permiten leer o modificar la canción almacenada en el nodo*/
    public Cancion getDato() {
        return dato;
    }

    public void setDato(Cancion dato) {
        this.dato = dato;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}