package bloqueStatic;

public class BlockExample {
    static {
        System.out.println("Bloque estatico ejecutado");//Se carga antes del main
    }

    static void main(String[] args) {
        System.out.println("Hola mundo...");
    }

}
