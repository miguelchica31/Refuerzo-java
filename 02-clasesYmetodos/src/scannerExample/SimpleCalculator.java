package scannerExample;

import java.util.Scanner;

public class SimpleCalculator {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int first = getNumber(sc , "Ingrese el primer numero");

        int second = getNumber(sc, "Ingrese el segundo numero");

        printArithmeticOperations(first , second);
        compareNumber(first , second);
    }

    public static int getNumber(Scanner scanner, String message){
        System.out.println(message);
        int number = scanner.nextInt();
        return number;
    }

    public static void printArithmeticOperations(int firsNumber , int secondNumber){
        System.out.println("La suma de a + b es de: " + (firsNumber + secondNumber));
        System.out.println("La resta de a - b es de: " + (firsNumber - secondNumber));
    }

    public static void compareNumber(int first , int second){
        if(first > second){
            System.out.println("El primer numero es mayor.");
        }
        else {
            System.out.println("El segundo numero es mayor.");
        }
    }
}
