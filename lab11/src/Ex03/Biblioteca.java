package Ex03;
import java.util.List;
import java.util.Scanner;

public class Biblioteca {
    private List<Item> itens;

    public Biblioteca(List<Item> itens) {
        this.itens = itens;
    }

    public void imprimirItens() {
        System.out.println("*** Biblioteca ***");
        int index = 1;
        for (Item item : itens) {
            System.out.println(index++ + " " + item.toString() + " [" + item.getState().getClass().getSimpleName() + "]");
        }
    }

    public void realizarOperacao(int index, int operacao) {
        Item item = itens.get(index - 1);  // Index começa de 1, ajustamos para o zero-based index da lista
        switch (operacao) {
            case 1:
                item.registrar();
                break;
            case 2:
                item.requisitar();
                break;
            case 3:
                item.devolver();
                break;
            case 4:
                item.reservar();
                break;
            case 5:
                item.cancelarReserva();
                break;
            default:
                System.out.println("Operação não válida");
        }
    }
}
