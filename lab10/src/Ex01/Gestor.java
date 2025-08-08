package Ex01;

public class Gestor implements Observer{
    protected String name;

    public Gestor(String name) {
        this.name = name;
    }

    @Override
    public void update(Produto produto) {
        System.out.println("Gestor " + this.name + " foi notificado que o produto " + produto.getDescription() + " está disponível");
    }

    public void addObserver(Produto produto){
        produto.addObserver(this);
    }

    public String getNome(){
        return this.name;
    }

    public void setNome(String nome){
        this.name = nome;
    }
}
