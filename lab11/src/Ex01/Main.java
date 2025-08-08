import Ex01.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Criando a lista de telemóveis
        List<MobilePhone> mobiles = new ArrayList<>();
        mobiles.add(new MobilePhone("Snapdragon", 999.99, 8, "12MP"));
        mobiles.add(new MobilePhone("Exynos", 799.99, 6, "16MP"));
        mobiles.add(new MobilePhone("A14 Bionic", 1099.99, 4, "12MP"));
        mobiles.add(new MobilePhone("Kirin", 899.99, 6, "20MP"));

        // Criando o contexto de ordenação
        SortContext context = new SortContext();

        // Solicitar ao usuário o critério de ordenação
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escolha o critério de ordenação: price, processor, memory, camera");
        String sortBy = scanner.nextLine();

        // Usar BubbleSort
        context.setStrategy(new BubbleSort());
        context.executeStrategy(mobiles, sortBy);

        // Usar SelectionSort
        context.setStrategy(new SelectionSort());
        context.executeStrategy(mobiles, sortBy);

        // Usar QuickSort
        context.setStrategy(new QuickSort());
        context.executeStrategy(mobiles, sortBy);

        scanner.close();
    }
}
