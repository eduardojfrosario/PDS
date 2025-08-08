package Ex02;

public class PizzaChef extends Chef {
    @Override
    boolean canCook(String order) {
        return order.toLowerCase().contains("pizza");
    }

    @Override
    void setNext(Chef chef) {
        next = chef;
    }

    @Override
    boolean cook(String order) {
        if (canCook(order)) {
            System.out.printf("PizzaChef: Starting to cook %s. Out in 7 minutes!\n", order);
            return true;
        } else if (next != null) {
            System.out.println("PizzaChef: I can't cook that");
            return next.cook(order);
        }
        System.out.println("PizzaChef: I can't cook that");
        return false;
    }
}
