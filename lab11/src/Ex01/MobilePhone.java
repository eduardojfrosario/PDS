package Ex01;

public class MobilePhone {
    protected String processador;
    protected double preco;
    protected int memoria;
    protected String camara;

    public MobilePhone(String processador, double preco, int memoria, String camara) {
        this.processador = processador;
        this.preco = preco;
        this.memoria = memoria;
        this.camara = camara;
    }

    public String getProcessador() {
        return processador;
    }

    public double getPreco() {
        return preco;
    }

    public int getMemoria() {
        return memoria;
    }

    public String getCamara() {
        return camara;
    }

    @Override
    public String toString() {
        return "MobilePhone{" +
                "processador='" + processador + '\'' +
                ", preco=" + preco +
                ", memoria=" + memoria +
                ", camara='" + camara + '\'' +
                '}';
    }
}