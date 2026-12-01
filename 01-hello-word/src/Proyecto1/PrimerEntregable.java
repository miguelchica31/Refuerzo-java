package Proyecto1;

import java.util.Scanner;

public class PrimerEntregable {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean repetir = true;
        do {

            System.out.println("Ingresa la edad del estudiante: ");
            int age = sc.nextInt();
            System.out.println("Ingrese la primera calificaion: ");
            int not1 = sc.nextInt();;
            System.out.println("Ingrese la segunda calificacion");
            int not2 = sc.nextInt();
            System.out.println("Ingrese la tercera calificacion");
            int not3 = sc.nextInt();

            int suma = not1 + not2 + not3;
            double promedio = suma / 3;

            if (promedio >= 6 ){
                System.out.println("El estudiante aprobo con una nota de :" + promedio);
            }
            else {
                System.out.println("El estudiante reprobo con una nota de :" + promedio);
            }
            System.out.println("¿Desea calificar a otro estudiantes? (1 para si , 0 para no)");
            int option = sc.nextInt();
            repetir = option ==1;


        } while(repetir);

        System.out.println("Programa cerrado ");
        sc.close();
        }
}
