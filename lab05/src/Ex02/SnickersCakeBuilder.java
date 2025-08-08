package Ex02;

public class SnickersCakeBuilder implements CakeBuilder{

    private Cake snickerCake;


    @Override
    public void setCakeShape(Shape shape) {
        snickerCake.setShape(shape);
    }

    @Override
    public void addCakeLayer() {
        snickerCake.addCakeLayer();
    }

    @Override
    public void addCreamLayer() {
        Cream middleCream = new Cream("Peanut Butter");
        snickerCake.setMidLayerCream(middleCream);
    }

    @Override
    public void addTopLayer() {
        Cream topCream = new Cream("Chocolate");
        snickerCake.setTopLayerCream(topCream);
    }

    @Override
    public void addTopping() {
        Topping topping = new Topping("Peanuts");
        snickerCake.setTopping(topping);
    }

    @Override
    public void addMessage(String message) {
        snickerCake.setMessage(message);
    }

    @Override
    public void createCake() {
        snickerCake = new Cake("Snickers");
    }

    @Override
    public Cake getCake() {
        return snickerCake;
    }
}
