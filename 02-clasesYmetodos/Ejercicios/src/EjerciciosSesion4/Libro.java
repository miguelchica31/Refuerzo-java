package EjerciciosSesion4;

public class Libro {

        String titulo, autor;
        int paginas;

        public Libro(String titulo){
            this(titulo, "Desconocido", 0);

        }

        public Libro(String titulo, String autor){
            this.titulo = titulo;
            this.autor = autor;
            totalLibros ++;
        }

        public Libro(String titulo, String autor, int paginas){
            this.titulo = titulo;
            this.autor = autor;
            this.paginas = paginas;
            totalLibros ++;
        }

        static int totalLibros = 0;

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", paginas='" + paginas + '\'' +
                '}';
    }
}
