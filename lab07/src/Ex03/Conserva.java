package Ex03;

public class Conserva implements Produto {
    String name;
    double weight;

    public Conserva (String name, double weight) {
        this.name = name;
        this.weight = weight;
    }


    @Override
    public void draw() {
        System.out.println("Conserva '" + name + "' - Weight : " + weight);
    }

    @Override
    public double getWeight() {
        return this.weight;
    }
}
