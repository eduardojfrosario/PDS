package Ex02;

public class ChocolateCakeBuilder implements CakeBuilder {

    private Cake chocolateCake;

    @Override
    public void setCakeShape(Shape shape) {
        chocolateCake.setShape(shape);
    }

    @Override
    public void addCakeLayer() {
        chocolateCake.addCakeLayer();
    }

    @Override
    public void addCreamLayer() {
        Cream middleCream = new Cream("Chocolate Cream");
        chocolateCake.setMidLayerCream(middleCream);
    }

    @Override
    public void addTopLayer() {
        Cream topCream = new Cream("Whipped_Cream");
        chocolateCake.setTopLayerCream(topCream);
    }

    @Override
    public void addTopping() {
        Topping topping = new Topping("Fruit");
        chocolateCake.setTopping(topping);
    }

    @Override
    public void addMessage(String message) {
        chocolateCake.setMessage(message);
    }

    @Override
    public void createCake() {
        chocolateCake = new Cake("Soft Chocolate");
    }

    @Override
    public Cake getCake() {
        return chocolateCake;
    }
}
