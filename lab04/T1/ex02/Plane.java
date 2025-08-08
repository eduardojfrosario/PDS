import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
/*
 * Representa um avião com diferentes classes de lugares.
 */
public class Plane {
    private int totalRows; // Número total de filas
    private int totalCols; // Número total de colunas
    private Map<String, int[][]> seatingPlans; // Classe -> plano de lugares
    private Map<String, Integer> totalSeats;   // Classe -> total de lugares
    private Map<String, Integer[]> classSeats; // Classe -> [filas, colunas]

    // Construtor
    public Plane(int rows, int columns, Map<String, Integer[]> classSeats) {

        this.totalRows = rows;
        this.totalCols = columns;
    
        // Inicializa o plano de lugares para cada classe
        seatingPlans = new HashMap<>();
        for (String classType : classSeats.keySet()) {
            int[][] seats = new int[classSeats.get(classType)[0]][classSeats.get(classType)[1]];
            seatingPlans.put(classType, seats);
        }
        this.classSeats = classSeats;
        this.totalSeats = new HashMap<>();
        computeTotalSeats();
    }
   
    // Devolve o total de lugares para cada classe
    private void computeTotalSeats(){
        for (String classType : classSeats.keySet()) {
            Integer[] seats = classSeats.get(classType);
            totalSeats.put(classType, seats[0] * seats[1]);
        }
    }    
    
    // Devolve o plano de lugares para uma classe
    public int[][] getSeatingPlan(String classType) {
        return seatingPlans.get(classType);
    }

    // Devolve a configuração de uma classe
    public Integer[] getClassConfig(String classType) {
        return classSeats.getOrDefault(classType, new Integer[]{0, 0});
    }
    
    // Devolve o total de lugares para uma classe
    public int getTotalSeats(String classType) {
        return totalSeats.getOrDefault(classType, 0);
    }

    // Devolve o número total de filas no avião
    public int getRows() {
        return totalRows;
    }

    // Devolve o número total de colunas no avião
    public int getColumns() {
        return totalCols;
    }

    // Devolve as classes disponíveis
    public List<String> getClassTypes() {
        return new ArrayList<>(seatingPlans.keySet());
    }
   
    // Verifica se uma classe existe e tem lugares
    // input: string com o tipo de classe
    // output: true se a classe existir e tiver lugares, false caso contrário
    public boolean hasClass(String classType) {
        return seatingPlans.containsKey(classType) && totalSeats.get(classType) > 0;
    }


}