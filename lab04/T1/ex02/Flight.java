import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Representa um voo com diferentes classes de lugares e gere as reservas.
 */
public class Flight {

    private String flightCode;
    private Plane plane;
    private int reservationCounter;
    private Map<String, Integer> availableSeats;

    public Flight(String flightCode, Plane plane) {
        this.flightCode = flightCode;
        this.plane = plane;
        this.reservationCounter = 1;
        this.availableSeats = new HashMap<>();
        for (String classType : plane.getClassTypes()) {
            availableSeats.put(classType, plane.getTotalSeats(classType));
        }
    }
    // Devolve o código do voo
    public String getFlightCode() {
        return flightCode;
    }
    
    // Devolve o contador de reservas
    public int getReservationCounter() {
        return reservationCounter;
    }

    // Verifica se há lugares disponíveis
    // input: classe e número de lugares
    // output: true se houver lugares disponíveis, false caso contrário
    public boolean checkAvailability(String classType, int numSeats) {
        return plane.hasClass(classType) && availableSeats.get(classType) >= numSeats;
    }

    // Reserva lugares no voo
    // input: classe e número de lugares
    // output: lista de lugares reservados
    public List<String> assignSeats(String classType, int numSeats) {
        if (!checkAvailability(classType, numSeats)) {
            return null; // lugares insuficientes
        }

        List<String> assignedSeats = new ArrayList<>();
        int[][] seatingPlan = plane.getSeatingPlan(classType);
        int seatsAssigned = 0;

        // o número correto de filas e colunas para a classe
        Integer[] classConfig = plane.getClassConfig(classType);
        int numRows = classConfig[0];
        int numCols = classConfig[1];

        for (int col = 0; col < numCols && seatsAssigned < numSeats; col++) {
            boolean rowCol = true;
            for (int row = 0; row < numRows; row++) {
                if (seatingPlan[row][col] != 0) {
                    rowCol = false;
                    break;
                }
            }
            if (rowCol) {  // Se a fila vazia
                for (int row = 0; row < numRows && seatsAssigned < numSeats; row++) {
                    seatingPlan[row][col] = reservationCounter;
                    char rowLabel = (char) ('A' + row);
                    assignedSeats.add(String.valueOf(col + 1) + rowLabel);
                    seatsAssigned++;
                }
            }
        }
    // Se não houver filas vazias suficientes, distribui sequencialmente nos assentos vagos
    for (int col = 0; col < numCols && seatsAssigned < numSeats; col++) {
        for (int row = 0; row < numRows && seatsAssigned < numSeats; row++) {
                if (seatingPlan[row][col] == 0) {
                    seatingPlan[row][col] = reservationCounter;
                    char rowLabel = (char) ('A' + row);
                    assignedSeats.add(String.valueOf(col + 1) + rowLabel);
                    seatsAssigned++;
                }
            }
    }
        availableSeats.put(classType, availableSeats.get(classType) - numSeats);
        reservationCounter++;
        return assignedSeats;
    }

    // Cancela uma reserva
    // input: número de reserva (p.e. 2)
    public boolean cancelReservation(int reservationNumber) {
        boolean cancelled = false;
        for (String classType : availableSeats.keySet()) {// Para cada classe percorre o plano de lugares
            int[][] seatingPlan = plane.getSeatingPlan(classType);
            int seatsFreed = 0;
            for (int row = 0; row < seatingPlan.length; row++) {
                for (int col = 0; col < seatingPlan[row].length; col++) {
                    if (seatingPlan[row][col] == reservationNumber) {
                        seatingPlan[row][col] = 0;
                        seatsFreed++;
                        cancelled = true;
                    }
                }
            }
            if (seatsFreed > 0) {
                availableSeats.put(classType, availableSeats.get(classType) + seatsFreed);
            }
        }
        return cancelled;
    }

    // Exibe o plano de lugares
    public void showSeatingPlan() {
        int totalRows = plane.getRows();
        int totalCols = plane.getColumns();

        // Imprime os números das colunas (1 até totalCols)
        System.out.print("    "); // Espaço para alinhar com a numeração das linhas
        for (int col = 1; col <= totalCols; col++) {
            System.out.printf("%2d ", col);
        }
        System.out.println();

        // Itera sobre todas as filas e imprime os assentos corretamente
        for (int row = 0; row < totalRows; row++) {
            char rowLabel = (char) ('A' + row); // Imprime a letra da fila
            System.out.print(rowLabel + "  "); // Espaço para alinhamento

            for (int col = 0; col < totalCols; col++) {
                int seatValue = getSeatValueForRow(row, col);
                if (seatValue == -1) {
                    System.out.print("   "); // Espaço vazio para lugares inexistentes
                } else {
                    System.out.printf("%2d ", seatValue);
                }
            }
            System.out.println();
        }
    }
    
    // Método auxiliar para obter o valor correto do assento
    private int getSeatValueForRow(int row, int col) {
        int[][] seatingPlan = new int[0][0];
        if(plane.hasClass("E")){
            if (col < plane.getClassConfig("E")[1]) {
                seatingPlan = plane.getSeatingPlan("E");
            } else {
                seatingPlan = plane.getSeatingPlan("T");
                col -= plane.getClassConfig("E")[1];
            } 
        }else if(plane.hasClass("T")){ seatingPlan = plane.getSeatingPlan("T");}
        if (row < seatingPlan.length && col < seatingPlan[0].length) {
            return seatingPlan[row][col]; // Retorna o valor do assento
        }

        return -1; // Indica um assento inexistente
    }
    
    // Exibe informações do voo
    public void showFlightInfo() {
        System.out.print("Codigo de voo " + flightCode + ". Lugares disponiveis: ");
        boolean first = true;
        boolean hasExec = false, hasTour = false;
    
        for (String classType : availableSeats.keySet()) {
            int seats = availableSeats.get(classType);
            if (plane.hasClass(classType)) {
                System.out.print(seats + " lugares em classe " +
                    (classType.equals("T") ? "Turistica" : "Executiva"));
                if (first) {
                    System.out.print("; ");
                    first = false;
                } else { System.out.print(". ");}
                if (classType.equals("T")) hasTour = true;
                if (classType.equals("E")) hasExec = true;
            }
        }
        if (!hasTour) {
            System.out.print(". Classe turistica nao disponivel neste voo.");
        }
        if (!hasExec) {
            System.out.print(". Classe executiva nao disponivel neste voo.");
        }
        System.out.println();
    }
}