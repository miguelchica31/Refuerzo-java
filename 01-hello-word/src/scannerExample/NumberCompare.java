package scannerExample;

import java.util.Scanner;

public class NumberCompare {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el primer numero.");
        int a = sc.nextInt();
        System.out.println("Imprimir a: " + a);
        System.out.println("Ingrese le segundo numero: ");
        int b = sc.nextInt();
        int suma = a + b;
        System.out.println("La suma de a y b es: " + suma);

    }
}
