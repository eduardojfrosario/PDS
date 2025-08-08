package Ex01;

import java.util.List;

public class BubbleSort implements SortStrategy{

    @Override
    public void sort(List<MobilePhone> mobiles, String sortBy) {
        int n = mobiles.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                // Ordenação com base no critério escolhido
                if (compare(mobiles.get(j), mobiles.get(j + 1), sortBy)) {
                    // Troca de elementos
                    MobilePhone temp = mobiles.get(j);
                    mobiles.set(j, mobiles.get(j + 1));
                    mobiles.set(j + 1, temp);
                }
            }
        }
        System.out.println("BubbleSort aplicado por " + sortBy + ": ");
        System.out.println(mobiles);
    }

    private boolean compare(MobilePhone a, MobilePhone b, String sortBy) {
        switch (sortBy) {
            case "price":
                return a.getPreco() > b.getPreco();
            case "processor":
                return a.getProcessador().compareTo(b.getProcessador()) > 0;
            case "memory":
                return a.getMemoria() > b.getMemoria();
            case "camera":
                return a.getCamara().compareTo(b.getCamara()) > 0;
            default:
                return false;
        }
    }
}
