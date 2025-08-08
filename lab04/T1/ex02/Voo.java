import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/*
 * Classe principal que responsável para interagir com o utilizador.
 */
public class Voo {

    private static FlightManager manager;

    public static void main(String[] args) {
        manager = new FlightManager();

        // Decide o modo de execução
        if (args.length > 0 && args[0].endsWith(".txt")) {
            processCommandsFromFile(args[0]); // Comandos a partir de um ficheiro
        } else if (args.length > 0) {
            processCommand(args); // Comando único
        } else {
            processInteractiveInput(); // Modo interativo
        }
    }

    // Método que lê comandos de um ficheiro de texto
    // input: nome do ficheiro
    private static void processCommandsFromFile(String fileName) {
        try (Scanner sc = new Scanner(new File(fileName))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] command = line.split("\\s+");
                processCommand(command);
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Ficheiro não encontrado: " + fileName);
            System.exit(1);
        }
    }

    // Método que lê comandos interativamente do utilizador
    private static void processInteractiveInput() {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("Escolha uma opcao: (H para ajuda) ");
                String line = sc.nextLine().trim();
                if (!line.isEmpty()) {
                    String[] command = line.split("\\s+");
                    processCommand(command);
                }
            }
        }
    }

    // Método que processa os comandos
    // input: array de strings com os argumentos
    private static void processCommand(String[] args) {
        if (args.length == 0 || args[0] == null) {
            printInformation();
            return;
        }

        String option = args[0].toUpperCase();
        switch (option) {
            case "":
                printInformation();
                break;
            case "H":
                printInformation(); 
                break;
            case "Q":
                exitSystem(); 
                break;
            case "R":
                readFlightInfo(args);
                break;
            case "P":
                displayPlan(args);
                break;
            case "S":
                bookSeat(args);
                break;
            case "C":
                cancelSeat(args);
                break;
            default:
                System.out.println("Opcao invalida. Insira H para ajuda");
                break;
        }
    }

    // Mostra o menu de ajuda
    private static void printInformation() {
        System.out.println("Uso: java Voo [ficheiro.txt] ou java Voo <opcao> <args> ou java Voo");
        System.out.println("Options:");
        System.out.println("  H - Mostrar ajuda");
        System.out.println("  Q - Sair do programa");
        System.out.println("  R [flight.txt] - Ler informacoes de um voo a partir de um ficheiro" +
         "e mostra informacoes sobre o voo");
        System.out.println("  P <flight_code> - Exibir plano de lugares");
        System.out.println("  S <flight_code> <classe> <num_lugares> - Reservar lugares");
        System.out.println("  C <reservation_code> - Cancelar uma reserva");
    }

    // Sai do programa
    private static void exitSystem() {
        System.out.println("A sair do programa...");
        System.exit(0);
    }

    // Mostra informações de um voo a partir do código
    // input: argumentos - R  e nome do ficheiro
    private static void readFlightInfo(String[] args) {
        if (args.length != 2 || !args[1].endsWith(".txt")) {
            System.out.println("Uso: R [flight.txt]");
            return;
        }
        manager.loadFlightData(args[1]);

    }

    // Exibe o plano de lugares de um voo
    // input: P e código do voo
    private static void displayPlan(String[] args) {
        if (args.length != 2) {
            System.out.println("Uso: P <flight_code>");
            return;
        }
        manager.showSeatingPlan(args[1]);
    }

    // Reserva lugares num voo
    // input: S, código do voo, classe e número de lugares
    private static void bookSeat(String[] args) {
        if (args.length != 4) {
            System.out.println("Uso: S <flight_code> <classe> <num_lugares>");
            return;
        }
        String flightCode = args[1];
        String classType = args[2];
        try {
            int numSeats = Integer.parseInt(args[3]);
            manager.addReservation(flightCode, classType, numSeats);
        } catch (NumberFormatException e) {
            System.out.println("O numero de lugares deve ser um inteiro.");
        }
    }

    // Cancela uma reserva
    // input: C e código da reserva( p.e. TP1930)
    private static void cancelSeat(String[] args) {
        if (args.length != 2) {
            System.out.println("Uso: C <reservation_code>");
            return;
        }
        manager.cancelReservation(args[1]);
    }
}