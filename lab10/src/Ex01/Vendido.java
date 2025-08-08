package Ex01;

public class Vendido implements Estado{

    @Override
    public void startLeilao(Produto produto) {
        System.out.println("O produto " + produto.getDescription() + " foi vendido!");
    }

    @Override
    public void finishLeilao(Produto produto) {
        System.out.println("O produto " + produto.getDescription() + " foi vendido!");
    }

    @Override
    public void restock(Produto produto) {
        System.out.println("O produto " + produto.getDescription() + " foi vendido!");
    }

    @Override
    public void sell(Produto produto) {
        System.out.println("O produto " + produto.getDescription() + " foi vendido!");
        vendas.add(produto);
    }

    @Override
    public void licitar(Produto produto, double valor) {
        System.out.println("O produto " + produto.getDescription() + " foi vendido!");
    }
}
