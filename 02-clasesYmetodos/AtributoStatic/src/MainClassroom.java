public class MainClassroom {

    static void main(String[] args) {
        Classroom classroom1 = new Classroom(" pablito");
        Classroom classroom2 = new Classroom(" marcos");

        classroom1.showInfo();
        classroom2.showInfo();

        Classroom.setSchoolName("Escuela 2"); // como es un atributo de la clase para acceder se debe llamar a la clase. Y su Modificacion es compartida.

        classroom1.showInfo();
        classroom2.showInfo();

    }

}
