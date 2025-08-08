import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/*
 * Classe que gere os voos e as suas reservas.
 */
public class FlightManager {
    private Map<String, Flight> flights; // mapa de voos

    public FlightManager() {
        this.flights = new HashMap<>();
    }

    // Adiciona um voo ao gestor
    public void addFlight(Flight flight) {
        flights.put(flight.getFlightCode(), flight);
    }

    // Carrega dados de um ficheiro de texto e adiciona um voo
    // input: nome do ficheiro
    // output: código do voo adicionado
    public String loadFlightData(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            Flight flight = null;
            // Lê a primeira linha -- configuração do voo
            if ((line = br.readLine()) != null && line.startsWith(":")) {
                flight = parseFlightConfig(line.trim());
                if (flight != null) {
                    addFlight(flight);
                    this.showFlightInfo(flight.getFlightCode());
                } else {
                    System.out.println("Configuração de voo invalida no ficheiro: " + fileName);
                    return "";
                }
            } else {
                System.out.println("O ficheiro deve comecar com uma linha de configuração (ex.: :TP1920:3x2:15x3)");
                return "";
            }
            // Lê as reservas
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    parseReservation(flight, line);
                }
            }
            return flight.getFlightCode();
        } catch (IOException e) {
            System.out.println("Erro ao carregar o ficheiro: " + e.getMessage());
        }
        return "";
    }

    // Processa a linha de configuração do voo
    // input: primeiras linhas do ficheiro
    // output: objeto Flight com a configuração do voo
    private Flight parseFlightConfig(String line) {
        String[] parts = line.split(":");
        if (parts.length < 2 || parts.length > 4) {
            return null;
        }
        String flightCode = parts[1].trim(); // Código do voo

        if (!flightCode.matches("[A-Z]{2}\\d{4}")) {
            System.out.println("Codigo de voo invalido: " + flightCode);
            return null;}

        if (flights.containsKey(flightCode)) {
            System.out.println("Voo ja existe: " + flightCode);
            return null;
        }
        Map<String, Integer[]> classSeats = new HashMap<>();
        int totalColumns = 0;
        int maxRows = 0;

        // Classe E
        if (parts.length == 4) {
            String[] execConfig = parts[2].split("x");
            if (execConfig.length != 2) return null;
            try {
                int execCols = Integer.parseInt(execConfig[0]); // Colunas
                int execRows = Integer.parseInt(execConfig[1]); // Filas
                classSeats.put("E", new Integer[] {execRows, execCols}); // Total de lugares
                totalColumns += execCols;
                maxRows = Math.max(maxRows, execRows);
            } catch (NumberFormatException e) {
                return null;
            }
        } else {
            classSeats.put("E", new Integer[] {0, 0}); // se a classe E não for especificada 
        }

        // Classe T
        String[] turConfig = parts[parts.length - 1].split("x");
        if (turConfig.length != 2) return null;
        try {
            int turCols = Integer.parseInt(turConfig[0]); // Colunas
            int turRows = Integer.parseInt(turConfig[1]); // Filas
            classSeats.put("T", new Integer[] {turRows, turCols}); // Total de lugares
            totalColumns += turCols;
            maxRows = Math.max(maxRows, turRows);
        } catch (NumberFormatException e) {
            return null;
        }
        if (!classSeats.containsKey("T")) {
            System.out.println("Erro: O voo precisa ter pelo menos a classe Turistica.");
            return null;
        } 
        Plane plane = new Plane(maxRows,totalColumns,classSeats);
        return new Flight(flightCode, plane);
    }

    // Processa uma linha de reserva
    // input: linha do ficheiro de texto e objeto Flight
    private void parseReservation(Flight flight, String line) {
        String[] parts = line.split("\\s+");
        if (parts.length != 2) {
            System.out.println("Formato de reserva invalido: " + line);
            return;
        }
        String classType = parts[0];
        try {
            int numSeats = Integer.parseInt(parts[1]);
            List<String> assignedSeats = flight.assignSeats(classType, numSeats);
            if (assignedSeats == null) {
            System.out.println("Nao foi possivel obter lugares para a reserva: " + classType + " " + numSeats);}
        } catch (NumberFormatException e) {
            System.out.println("Numero de lugares invalido na reserva: " + line);
        }
    }

    // Adiciona uma nova reserva
    public void addReservation(String flightCode, String classType, int numSeats) {
        Flight flight = flights.get(flightCode);
        if (flight == null) {
            System.out.println("Voo nao encontrado.");
            return;
        }
        List<String> assignedSeats = flight.assignSeats(classType, numSeats);
        if (assignedSeats == null) {
            System.out.println("Nao foi possivel obter lugares para a reserva: " + classType + " " + numSeats);
        } else {
            String reservationCode = flightCode + ":" + (flight.getReservationCounter() - 1);
            System.out.println(reservationCode + " = " + String.join(" | ", assignedSeats));
        }
    }

    // Cancela uma reserva
    // input: código da reserva (ex.: TP1920:2)
    public void cancelReservation(String reservationCode) {
        String[] parts = reservationCode.split(":");
        if (parts.length != 2) {
            System.out.println("Formato de codigo de reserva invalido. Use <flight_code>:<number>");
            return;
        }
        String flightCode = parts[0];
        try {
            int reservationNumber = Integer.parseInt(parts[1]);
            Flight flight = flights.get(flightCode);
            if (flight != null) {
              boolean success = flight.cancelReservation(reservationNumber);
              if (!success) {
                System.out.println("Reserva nao encontrada."); } else 
                {System.out.println("Reserva " + flightCode + ":" + reservationNumber + " cancelada.");}
            } else {
                System.out.println("Voo nao encontrado."+ flightCode);}
        } catch (NumberFormatException e) {
            System.out.println("O numero da reserva deve ser um inteiro.");
        }
    }

    // Mostra o plano de lugares
    // input: código do voo
    public void showSeatingPlan(String flightCode) {
        Flight flight = flights.get(flightCode);
        if (flight != null) {
            flight.showSeatingPlan();
        } else {
            System.out.println("Voo nao encontrado." + flightCode);
        }
    }

    // Mostra informações do voo
    // input: código do voo
    public void showFlightInfo(String flightCode) {
        Flight flight = flights.get(flightCode);
        if (flight != null) {
            flight.showFlightInfo();
        } else {
            System.out.println("Voo nao encontrado.");
        }
    }
}