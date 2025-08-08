public class Voo {
    private String code;
    private Aviao aviao;
    
    public Voo(String code, Aviao aviao) {
        this.code = code;
        this.aviao = aviao;
    }

    public String getCode() {
        return code;
    }

    public Aviao getAviao() {
        return aviao;
    }

    public int calcularLugares(String classe) {
        String[] configLugares;
        int totalLugares = 0;
        if (classe.equals("E") && aviao.getExecutivo().isEmpty()) {
            return 0;
        }

        if (classe.equals("E")) {  
            configLugares = aviao.getExecutivo().split("x");
        } else if (classe.equals("T")) {  
            configLugares = aviao.getTuristico().split("x");
        } else {
            return 0;  // Se a classe não for válida
        }

        // Calcular o numero total de lugares
        int filas = Integer.parseInt(configLugares[0]);
        int lugaresPorFila = Integer.parseInt(configLugares[1]);

        totalLugares = filas * lugaresPorFila;
        return totalLugares;
    }

    @Override
    public String toString() {
        return "Voo [code=" + code + ", aviao=" + aviao + "]";
    }
}