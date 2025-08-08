package Ex01;

import java.util.List;

public class SelectionSort implements SortStrategy{

    @Override
    public void sort(List<MobilePhone> mobiles, String sortBy) {
        int n = mobiles.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (compare(mobiles.get(j), mobiles.get(minIndex), sortBy)) {
                    minIndex = j;
                }
            }
            // Troca de elementos
            MobilePhone temp = mobiles.get(minIndex);
            mobiles.set(minIndex, mobiles.get(i));
            mobiles.set(i, temp);
        }
        System.out.println("SelectionSort aplicado por " + sortBy + ": ");
        System.out.println(mobiles);
    }

    private boolean compare(MobilePhone a, MobilePhone b, String sortBy) {
        switch (sortBy) {
            case "price":
                return a.getPreco() < b.getPreco();
            case "processor":
                return a.getProcessador().compareTo(b.getProcessador()) < 0;
            case "memory":
                return a.getMemoria() < b.getMemoria();
            case "camera":
                return a.getCamara().compareTo(b.getCamara()) < 0;
            default:
                return false;
        }
    }
}
