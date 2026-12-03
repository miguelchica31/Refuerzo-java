package EjerciciosSesion4;

public class LibroMain {
    static void main(String[] args) {
        Libro libro1 = new Libro("El mito", "Gabriel" , "200");
        System.out.println("El libro es: " + libro1);

        Libro libro2 = new Libro("300");
        System.out.println("El libro es: " + libro2);

        Libro libro3 = new Libro("King" , "Tu");
        System.out.println("El libro es: " + libro3);

        Libro libro4 = new Libro("tutu","tuta");

        Libro libro5 = new Libro("gool");

        System.out.println("El total de libros son: " + Libro.totalLibros);
    }


}
