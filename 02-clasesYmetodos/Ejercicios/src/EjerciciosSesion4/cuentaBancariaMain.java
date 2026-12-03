package EjerciciosSesion4;

import java.util.Scanner;

public class cuentaBancariaMain {
    static void main(String[] args) {

        cuentaBancaria cuenta1 = new cuentaBancaria("Miguel", 10);

        cuenta1.depositar(-3);
        cuenta1.retirar(11);

        System.out.println(cuenta1);

    }
}
