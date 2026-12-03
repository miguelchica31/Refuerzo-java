public class MainMath {

    //Para acceder a un metodo static solo se debe invocar a la clase, mientras que de otra forma debo de crear una instancia de la clase para acedder al metodo.
    static void main(String[] args) {
        int result = MathExample.add(2,2);
        System.out.println("La suma es: " + result);

        MathExample mathexample1 = new MathExample();
        result = mathexample1.subtract(10,6);
        System.out.println("La resta es :" + result);
    }

}
