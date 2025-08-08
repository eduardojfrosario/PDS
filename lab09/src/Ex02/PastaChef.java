package Ex02;

public class PastaChef extends Chef {
    @Override
    boolean canCook(String order) {
        return order.toLowerCase().contains("pasta");
    }

    @Override
    void setNext(Chef chef) {
        next = chef;
    }

    @Override
    boolean cook(String order) {
        if (canCook(order)) {
            System.out.printf("PastaChef: Starting to cook %s. Out in 14 minutes!\n", order);
            return true;
        } else if (next != null) {
            System.out.println("PastaChef: I can't cook that");
            return next.cook(order);
        }
        System.out.println("PastaChef: I can't cook that");
        return false;
    }
}
