package Ex02;

public class DesserChef extends Chef {
    @Override
    boolean canCook(String order) {
        return order.toLowerCase().contains("dessert");
    }

    @Override
    void setNext(Chef chef) {
        next = chef;
    }

    @Override
    boolean cook(String order) {
        if (canCook(order)) {
            System.out.printf("DessertChef: Starting to cook %s. Out in 17 minutes!\n", order);
            return true;
        } else if (next != null) {
            System.out.println("DessertChef: I can't cook that");
            return next.cook(order);
        }
        System.out.println("DessertChef: I can't cook that");
        return false;
    }
}
