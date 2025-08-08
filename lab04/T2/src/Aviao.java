public class Aviao {
    private String modelo;
    private String executivo, turistico;    // exemplo: 3x2
    
    public Aviao(String modelo, String executivo, String turistico) {
        this.modelo = modelo;
        this.turistico = turistico;
        this.executivo = executivo;
    }

    public String getModelo() {
        return modelo;
    }

    public String getExecutivo() {
        return executivo;
    }

    public String getTuristico() {
        return turistico;
    }

    @Override
    public String toString() {
        return "Aviao [modelo=" + modelo + ", executivo=" + executivo + ", turistico=" + turistico + "]";
    }
}
