package Ex03;

public class Bebida implements Produto{
    String name;
    double weight;

    public Bebida(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }


    @Override
    public void draw() {
        System.out.println("Bebida '" + name + "' - Weight : " + weight);
    }

    @Override
    public double getWeight() {
        return this.weight;
    }
}
