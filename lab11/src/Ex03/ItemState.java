package Ex03;

public interface ItemState {
    void registrar(Item item);
    void requisitar(Item item);
    void devolver(Item item);
    void reservar(Item item);
    void cancelarReserva(Item item);
}
