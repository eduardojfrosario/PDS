package Ex01;

public class EmLeilao implements Estado{

    @Override
    public void startLeilao(Produto produto) {
        System.out.println("O produto " + produto.getDescription() + " entrou em leilão!");
    }

    @Override
    public void finishLeilao(Produto produto) {
        if (produto.licitado == true) {
            System.out.println("O produto " + produto.getDescription() + " foi licitado (terminou o leilão)!");
            this.sell(produto);
        } else {
            System.out.println("O produto " + produto.getDescription() + " não foi licitado. (terminou o leilão)");
            this.restock(produto);
        }
        return;
    }

    @Override
    public void restock(Produto produto) {
        System.out.println("O produto " + produto.getDescription() + " voltou para stock.");
        produto.setState(new EmStock());
        produto.notifyObservers();
    }

    @Override
    public void sell(Produto produto) {
        System.out.println("O produto " + produto.getDescription() + " foi vendido!");
        vendas.add(produto);
        produto.notifyObservers();
        produto.setState(new EmStock());
    }

    @Override
    public void licitar(Produto produto, double valor) {
        System.out.println("O produto " + produto.getDescription() + " foi licitado por " + valor + " euros.");
        produto.licitar(valor);
        produto.notifyObservers();
    }
}
