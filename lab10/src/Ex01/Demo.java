package Ex01;

public class Demo {

    public static void main(String[] args) {
        // Criar produtos
        Produto produto1 = new Produto(101, "Produto A", 15.0);
        Produto produto2 = new Produto(102, "Produto B", 25.0);

        // Criar clientes
        Cliente cliente1 = new Cliente("Carlos");
        Cliente cliente2 = new Cliente("Ana");
        Cliente cliente3 = new Cliente("Pedro");

        // Criar gestores
        Gestor gestor1 = new Gestor("José");
        Gestor gestor2 = new Gestor("Maria");

        // Associar clientes e gestores aos produtos
        produto1.addObserver(cliente1);
        produto1.addObserver(cliente2);
        produto1.addObserver(gestor1);
        produto2.addObserver(cliente3);
        produto2.addObserver(gestor2);

        // Iniciar leilão para ambos os produtos
        produto1.leilaoStarted();
        produto2.leilaoStarted();

        // Realizar licitações
        produto1.licitar(12.0);  // Produto A é licitado por Carlos
        produto2.licitar(30.0);  // Produto B é licitado por Pedro

        // Alterar o estado do produto2
        produto2.leilaoStarted();  // Reinicia leilão de Produto B
        produto2.licitar(35.0);      // Produto B recebe nova licitação

        // Produtos estão agora em leilão com licitações
    }
}
