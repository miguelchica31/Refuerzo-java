package EjerciciosSesion4;

import java.util.Arrays;

public class Estudiante {

    private String nombre;
    private double[] notas;

    public Estudiante(String nombre, double[] notas){
        this.nombre = nombre;
        this.notas = notas;
    }

    public double promedio(){
        double suma = 0;
        for (double nota : notas){
            suma += nota;
        }
        return suma / notas.length;
    }

    public boolean aprobo(){
        if (promedio()>=3.0){
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", notas=" + Arrays.toString(notas) +
                '}';
    }
}
