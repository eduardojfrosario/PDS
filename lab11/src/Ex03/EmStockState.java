package Ex03;

public class EmStockState implements ItemState{
    @Override
    public void registrar(Item item) {
        System.out.println("Item registado e em stock.");
        item.setState(new DisponivelState());
    }

    @Override
    public void requisitar(Item item) {
        System.out.println("Não pode requisitar, o item está em stock.");
    }

    @Override
    public void devolver(Item item) {
        System.out.println("Não pode devolver, o item não foi requisitado.");
    }

    @Override
    public void reservar(Item item) {
        System.out.println("Não pode reservar, o item está em stock.");
    }

    @Override
    public void cancelarReserva(Item item) {
        System.out.println("Não há reserva para cancelar.");
    }
}
