package relaciones;

public class House {
    private Room room; // CLase con Atributos que son otras clases.
    private Door door; // Composicion si se destruye la casa se destruyen las ventanas y puertas.
    private Owner owner; // Asociacion: ya que el propietario no depende de la casa, es decir la casa no esta construida de propietarios.

    public House(Room room, Door door, Owner owner) {
        this.room = room;
        this.door = door;
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "House{" +
                "room=" + room +
                ", door=" + door +
                ", owner=" + owner +
                '}';
    }
}
