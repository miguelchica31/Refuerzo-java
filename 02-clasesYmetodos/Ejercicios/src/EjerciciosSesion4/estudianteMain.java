package EjerciciosSesion4;

public class estudianteMain {
    static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante("Miguel",new double[]{4.5, 3.0, 2.8});
        Estudiante estudiante2 = new Estudiante("camilo" ,new double[]{4.5, 2.0, 2.8});
        Estudiante estudiante3 = new Estudiante("kate", new double[]{1.5, 3.0, 2.8});

        estudiante1.aprobo();
        estudiante2.aprobo();
        estudiante3.aprobo();
    }


}
