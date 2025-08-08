package Ex02;

import java.util.ArrayList;
import java.util.List;

public class Ex02 {
    public static void main(String[] args) {
        List<String> orders = new ArrayList<>();
        Chef sushiChef = new SushiChef();
        Chef pastaChef = new PastaChef();
        Chef burgerChef = new BurgerChef();
        Chef pizzaChef = new PizzaChef();
        Chef dessertChef = new DesserChef();
        sushiChef.setNext(pastaChef);
        pastaChef.setNext(burgerChef);
        burgerChef.setNext(pizzaChef);
        pizzaChef.setNext(dessertChef);

        orders.add("Can I please get a veggie burger?");
        orders.add("Can I please get a Pasta Carbonara?");
        orders.add("Can I please get a PLAIN PIZZA?");
        orders.add("Can I please get a sushi nigiri and sashimi?");
        orders.add("Can I please get a salad with tuna?");
        orders.add("Can I please get a strawberry ice cream and waffles dessert?");

        for (String fullOrder : orders) {
            String order = fullOrder.substring(19, fullOrder.length() - 1);
            System.out.println(fullOrder);
            if (!sushiChef.cook(order)) {
                System.out.println("We're sorry but that request can't be satisfied by our service!");
            }
            System.out.println();
        }
    }
}
