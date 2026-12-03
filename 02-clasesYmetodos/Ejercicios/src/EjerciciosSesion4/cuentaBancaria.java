package EjerciciosSesion4;

import java.util.Scanner;

public class cuentaBancaria {
    private String titular;
    private double saldo;

    public cuentaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

   public void depositar(double monto){
       if(monto > 0){
           this.saldo += monto;
           System.out.println("Su nuevo saldo es de: " + saldo);
       }
       else{
           System.out.println("Ingrese un valor valido a Depositar");
       }
   }

   public void retirar(double monto){
       if(monto < saldo && monto <= saldo){
           this.saldo -= monto;
           System.out.println("Su nuevo saldo es de: " + saldo);
       }
       else{
           System.out.println("Ingrese un valor valido a Retirar");
       }
   }

    @Override
    public String toString() {
        return
                "Cuenta de: '" + titular + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}
