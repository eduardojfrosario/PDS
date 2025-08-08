package Ex03;

public class EmprestadoState implements ItemState{

    @Override
    public void registrar(Item item) {
        System.out.println("Não é possível registar, o item já foi emprestado.");
    }

    @Override
    public void requisitar(Item item) {
        System.out.println("O item já foi requisitado.");
    }

    @Override
    public void devolver(Item item) {
        System.out.println("Item devolvido e disponível.");
        item.setState(new DisponivelState());
    }

    @Override
    public void reservar(Item item) {
        System.out.println("Não é possível reservar, o item está emprestado.");
    }

    @Override
    public void cancelarReserva(Item item) {
        System.out.println("Sem reserva para cancelar.");
    }
}
