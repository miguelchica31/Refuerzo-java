package bucles;

public class Bucle {
    static void main(String[] args) {
        for (double i = 1; i<5; i++){
            System.out.println("El valor es: " + i);
        }
        System.out.println();
        int counter = 0;
        while(counter < 5){

            System.out.println("counter: " + counter);
            counter++;
        }
        System.out.println();
        int counter2 = 0;
        do{
            System.out.println("Counter 2: " + counter2);
            counter2++;
        }while (counter2<5);
    }
}
