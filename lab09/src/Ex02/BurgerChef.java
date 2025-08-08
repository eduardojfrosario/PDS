package Ex02;

public class BurgerChef extends Chef {
    @Override
    boolean canCook(String order) {
        return order.toLowerCase().contains("burger");
    }

    @Override
    void setNext(Chef chef) {
        next = chef;
    }

    @Override
    boolean cook(String order) {
        if (canCook(order)) {
            System.out.printf("BurgerChef: Starting to cook %s. Out in 19 minutes!\n", order);
            return true;
        } else if (next != null) {
            System.out.println("BurgerChef: I can't cook that");
            return next.cook(order);
        }
        System.out.println("BurgerChef: I can't cook that");
        return false;
    }
}
