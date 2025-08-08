package Ex03;

public class Item {
    private ItemState state;
    private String titulo;
    private String autor;

    public Item(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.state = new EmStockState();
    }

    public void setState(ItemState state) {
        this.state = state;
    }

    public ItemState getState() {
        return state;
    }

    public void registrar() {
        state.registrar(this);
    }

    public void requisitar() {
        state.requisitar(this);
    }

    public void devolver() {
        state.devolver(this);
    }

    public void reservar() {
        state.reservar(this);
    }

    public void cancelarReserva() {
        state.cancelarReserva(this);
    }

    @Override
    public String toString() {
        return "Título: " + titulo + ", Autor: " + autor;
    }
}
