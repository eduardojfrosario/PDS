package Ex03;

public class Doce implements Produto {
    String name;
    double weight;

    public Doce(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }


    @Override
    public void draw() {
        System.out.println("Doce '" + name + "' - Weight : " + weight);
    }

    @Override
    public double getWeight() {
        return this.weight;
    }
}
