public class Reserva {
    private String classe;
    private int lugares;

    public Reserva(String classe, int lugares) {
        this.classe = classe;
        this.lugares = lugares;
    }

    public String getClasse() {
        return classe;
    }

    public int getLugares() {
        return lugares;
    }

    @Override
    public String toString() {
        return classe + " " + lugares;
    }
}
