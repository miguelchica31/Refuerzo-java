package HouseExample;

public class House {
    int doors;
    int windows;
    double size;

    void openDoor(){
        System.out.println("La puerta esta abierta");
    }

    double calcularArea(){
        return size * size;
    }

    public House(int doors, int windows, double size){
        this.doors = doors;
        this.windows = windows;
        this.size = size;
    }



}
