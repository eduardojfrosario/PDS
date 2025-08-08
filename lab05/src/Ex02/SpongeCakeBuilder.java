package Ex02;

public class SpongeCakeBuilder implements CakeBuilder{

    private Cake spongeCake;

    @Override
    public void setCakeShape(Shape shape) {
        spongeCake.setShape(shape);
    }

    @Override
    public void addCakeLayer() {
        spongeCake.addCakeLayer();
    }

    @Override
    public void addCreamLayer() {
        Cream middleCream = new Cream("Peanut Butter");
        spongeCake.setMidLayerCream(middleCream);
    }

    @Override
    public void addTopLayer() {
        Cream topCream = new Cream("Whipped_Cream");
        spongeCake.setTopLayerCream(topCream);
    }

    @Override
    public void addTopping() {
        Topping topping = new Topping("Fruit");
        spongeCake.setTopping(topping);
    }

    @Override
    public void addMessage(String message) {
        spongeCake.setMessage(message);
    }

    @Override
    public void createCake() {
        spongeCake = new Cake("Sponge");
    }

    @Override
    public Cake getCake() {
        return spongeCake;
    }
}
