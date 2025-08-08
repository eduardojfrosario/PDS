package Ex03;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Criando alguns itens para a biblioteca
        Item item1 = new Item("Java Anti-Stress", "Omodionah");
        Item item2 = new Item("A Guerra dos Padrões", "Jorge Omel");
        Item item3 = new Item("A Procura da Luz", "Khumatkli");

        // Criando uma lista de itens para a biblioteca
        List<Item> itens = List.of(item1, item2, item3);

        // Criando a biblioteca
        Biblioteca biblioteca = new Biblioteca(itens);

        Scanner scanner = new Scanner(System.in);

        // Loop de interação com o funcionário
        while (true) {
            // Imprimir livros e seus estados
            biblioteca.imprimirItens();

            // Solicitar operação ao funcionário
            System.out.println(">> <livro>, <operação: (1)regista; (2)requisita; (3)devolve; (4)reserva; (5)cancela");
            System.out.print(">> ");
            String input = scanner.nextLine();
            String[] inputs = input.split(",");

            // Extraindo livro e operação
            int livroIndex = Integer.parseInt(inputs[0].trim());
            int operacao = Integer.parseInt(inputs[1].trim());

            // Realizando a operação
            biblioteca.realizarOperacao(livroIndex, operacao);
        }
    }
}

