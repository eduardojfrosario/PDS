package Ex01;

public class EmStock implements Estado{

    @Override
    public void startLeilao(Produto produto) {
        System.out.println("O produto " + produto.getDescription() + " foi para leilão!");

        Thread thread = new Thread(() -> {
            try {
                Thread.sleep(5000);
                produto.getState().finishLeilao(produto);
            } catch (InterruptedException e) {
                System.out.println("Erro na thread");
            }
        });

        thread.start();
        produto.setState(new EmLeilao());
        produto.notifyObservers();
    }

    @Override
    public void finishLeilao(Produto produto) {
        System.out.println("O produto " + produto.getDescription() + " já não está em leilão!");
    }

    @Override
    public void restock(Produto produto) {
        System.out.println("O produto " + produto.getDescription() + " está em stock!");
    }

    @Override
    public void sell(Produto produto) {
        System.out.println("O produto " + produto.getDescription() + " não está em leilão!");
    }

    @Override
    public void licitar(Produto produto, double valor) {
        System.out.println("O produto " + produto.getDescription() + " já não está em leilão!");
    }
}
