package Ex02;

public class YogurtCakeBuilder implements CakeBuilder{

    private Cake yogurtCake;

    @Override
    public void setCakeShape(Shape shape) {
        yogurtCake.setShape(shape);
    }

    @Override
    public void addCakeLayer() {
        yogurtCake.addCakeLayer();
    }

    @Override
    public void addCreamLayer() {
        Cream middleCream = new Cream("Vanilla");
        yogurtCake.setMidLayerCream(middleCream);
    }

    @Override
    public void addTopLayer() {
        Cream topCream = new Cream("Red_Berries");
        yogurtCake.setTopLayerCream(topCream);
    }

    @Override
    public void addTopping() {
        Topping topping = new Topping("Chocolate");
        yogurtCake.setTopping(topping);
    }

    @Override
    public void addMessage(String message) {
        yogurtCake.setMessage(message);
    }

    @Override
    public void createCake() {
        yogurtCake = new Cake("Yogurt");
    }

    @Override
    public Cake getCake() {
        return yogurtCake;
    }
}
