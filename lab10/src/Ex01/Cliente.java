package Ex01;

public class Cliente implements Observer{
    private String name;

    public Cliente (String name) {
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void update(Produto produto) {
        System.out.println("O cliente " + this.name + " recebeu notificação que o produto " + produto.getDescription() +" com o código " + produto.getUnique_code() + " alterou o estado.");
    }

    public void licitarProduto (Produto produto, double valor) {
        produto.getState().licitar(produto, valor);
    }
}
