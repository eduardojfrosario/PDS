package Ex01;

public class FruitJuice extends Portion{
    private String fruit = "Orange";

    public FruitJuice() {
        super("FruitJuice", Temperature.COLD, State.Liquid);
    }

    public FruitJuice(String fruit) {
        super("FruitJuice", Temperature.COLD, State.Liquid);
        this.fruit = fruit;
    }

    public String getFruit() {
        return fruit;
    }

    @Override
    public String toString() {
        return name + ": " + fruit + ", Temperature " + temperature + ", State " + state;
    }
}
