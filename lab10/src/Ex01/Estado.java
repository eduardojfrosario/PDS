package Ex01;

import java.util.ArrayList;
import java.util.List;

public interface Estado {

    public List<Produto> vendas = new ArrayList<>();

    public void startLeilao(Produto produto);
    public void finishLeilao(Produto produto);
    public void restock(Produto produto);
    public void sell(Produto produto);
    public void licitar(Produto produto, double valor);

}
