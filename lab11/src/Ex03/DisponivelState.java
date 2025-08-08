package Ex03;

public class DisponivelState implements ItemState{

    @Override
    public void registrar(Item item) {
        System.out.println("Item já registado e disponível.");
    }

    @Override
    public void requisitar(Item item) {
        System.out.println("Item requisitado e emprestado.");
        item.setState(new EmprestadoState());
    }

    @Override
    public void devolver(Item item) {
        System.out.println("Não pode devolver, o item não foi requisitado.");
    }

    @Override
    public void reservar(Item item) {
        System.out.println("Item reservado.");
        item.setState(new ReservadoState());  // Transição para "Reservado"
    }

    @Override
    public void cancelarReserva(Item item) {
        System.out.println("Sem reserva para cancelar.");
    }
}
