package Ex03;

import java.util.ArrayList;


public class Caixa implements Produto {

    String name;
    double weight;
    ArrayList<Produto> produtosCaixa;

    public Caixa(String name, double weight) {
        this.name = name;
        this.weight = weight;
        this.produtosCaixa = new ArrayList<Produto>();
    }

    public void add(Produto produto){
        produtosCaixa.add(produto);
    }


    @Override
    public void draw() {
        System.out.println("* Caixa '" + name + "' [ Weight: " + weight + "; Total: " + getWeight() + " ]");
        for (Produto produto : produtosCaixa) {
            produto.draw();
        }
    }

    @Override
    public double getWeight() {
        double totalWeight = this.weight;
        for (Produto produto : produtosCaixa) {
            totalWeight += produto.getWeight();
        }
        return totalWeight;
    }

}
