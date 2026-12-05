import java.util.Objects;
/*Al crear una instancia de Cancion, el constructor valida que el título
  y el artista no estén vacíos que la duración sea positiva;
  limpia los espacios en blanco extremos del texto y
  guarda los valores sin permitir que se modifiquen después*/

public class Cancion {
    private final int id;
    private final String titulo;
    private final String artista;
    private final int duracionSegundos;

    public Cancion(int id, String titulo, String artista, int duracionSegundos) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        if (artista == null || artista.isBlank()) {
            throw new IllegalArgumentException("El artista no puede estar vacío.");
        }
        if (duracionSegundos <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor que 0 segundos.");
        }
        this.id = id;
        this.titulo = titulo.trim();
        this.artista = artista.trim();
        this.duracionSegundos = duracionSegundos;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    public int getDuracionSegundos() {
        return duracionSegundos;
    }

    public String getDuracionFormateada() {
        int minutos = duracionSegundos / 60;
        int segundos = duracionSegundos % 60;
        return String.format("%d:%02d", minutos, segundos);
    }

    @Override
    public String toString() {
        return String.format("[%d] %s — %s (%s)", id, titulo, artista, getDuracionFormateada());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cancion cancion)) return false;
        return id == cancion.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}