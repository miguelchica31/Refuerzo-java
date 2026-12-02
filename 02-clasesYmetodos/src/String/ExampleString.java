package String;

public class ExampleString {
    static void main(String[] args) {

        String name = "Miguel";
        String name2 = new String("Miguel"); //como es un String creado con un constructor queda afuera del pool de Strings
        String name3 = "Miguel";

        System.out.println(name == name3);
        System.out.println(name == name2);

        Person persona = new Person("Miguel", "Chica");

        System.out.println(persona.toString());
    }
}
