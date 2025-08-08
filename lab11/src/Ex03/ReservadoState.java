package Ex03;

public class ReservadoState implements ItemState{

    @Override
    public void registrar(Item item) {
        System.out.println("Não pode registar, o item está reservado.");
    }

    @Override
    public void requisitar(Item item) {
        System.out.println("Não pode requisitar, o item está reservado.");
    }

    @Override
    public void devolver(Item item) {
        System.out.println("Não pode devolver, o item não foi requisitado.");
    }

    @Override
    public void reservar(Item item) {
        System.out.println("O item já está reservado.");
    }

    @Override
    public void cancelarReserva(Item item) {
        System.out.println("Reserva cancelada.");
        item.setState(new DisponivelState());
    }
}
