package EjerciciosSesion4;

public class Libro {

        String titulo, autor, paginas;

        public Libro(){
            this.titulo = "";
            this.autor = "";
            this.paginas = "";
            totalLibros ++;
        }
        public Libro(String titulo){
            this.titulo = titulo;
            totalLibros ++;
        }

        public Libro(String titulo, String autor){
            this.titulo = titulo;
            this.autor = autor;
            totalLibros ++;
        }

        public Libro(String titulo, String autor, String paginas){
            this.titulo = titulo;
            this.autor = autor;
            this.paginas = paginas;
            totalLibros ++;
        }

        static int totalLibros = 0;

}
