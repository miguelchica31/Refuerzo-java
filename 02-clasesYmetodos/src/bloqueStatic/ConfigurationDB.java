package bloqueStatic;

public class ConfigurationDB {

    static String URl;
    static String USER;

    static {
        URl = "kjbenwrfuiwncoww"; //Los bloques estaticos cargan una sola vez antes del main.
        USER = "admin";
        System.out.println("Configuracion cargada...");
    }
}
