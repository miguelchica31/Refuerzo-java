package HouseExample;

public class HouseMain {
    static void main(String[] args) {
        House myHouse = new House(4,6,20);

        System.out.println("La cantidad de puertas de la casa es: " + myHouse.doors);
        myHouse.openDoor();
        double area = myHouse.calcularArea();

        System.out.println("El area de la casa es: " + area);
    }
}
