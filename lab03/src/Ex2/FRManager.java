package Ex2;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class FRManager {
    public static void main(String[] args) throws FileNotFoundException {
        String input;
        HashMap<String, Flight> flightList = new HashMap<>();

        if (args.length != 0) {
            File file = new File(args[0]);
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                input = scanner.nextLine();
                options(input, flightList);
            }

        } else {
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("Escolha um opção: (H para ajuda)");
                input = sc.nextLine();
                options(input, flightList);
            }
        }


    }

    public static void options(String input, HashMap<String, Flight> flightList) {
        String[] line;
        String code;
        Flight flight;

        switch (input.charAt(0)) {
            case 'H', 'h': // help
                help();
                break;

            case 'R', 'r': // read from file
                line = input.split(" ");
                if (line.length != 2) {
                    System.out.println("Opção inválida (H para ajuda)");
                    break;
                }

                File file = new File(line[1]);
                try {
                    flight = readFromFile(file);
                    flightList.put(flight.getCode(), flight);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                break;

            case 'P', 'p': // Print the seats of a flight
                line = input.split(" ");
                if (line.length != 2) {
                    System.out.println("Opção inválida (H para ajuda)");
                    break;
                }
                try {
                    flight = flightList.get(line[1]);
                    System.out.println(flight);
                } catch (Exception e) {
                    System.out.println("Código de voo inválido");
                }
                break;

            case 'S', 's': // add reservation to flight
                line = input.split(" ");
                code = line[1];
                flight = flightList.get(code);
                FlightClass fclass;

                if (line[2].equals("T"))
                    fclass = FlightClass.TOURISTIC;
                else
                    fclass = FlightClass.EXECUTIVE;

                Reservation reservation = new Reservation(Integer.parseInt(line[3]), fclass);
                flight.placeReservation(reservation);
                System.out.println(flight.getReservationSeats(flight.getReservations().indexOf(reservation) + 1));
                break;

            case 'C', 'c': // cancel reservation
                try {
                    line = input.split(" ");
                    String[] info = line[1].split(":");
                    code = info[0];
                    flight = flightList.get(code);
                    String seatNames = flight.getReservationSeats(Integer.parseInt(info[1]));
                    flight.removeReservation(Integer.parseInt(info[1]));
                    System.out.println("Cancelada reserva: " + seatNames);
                } catch (Exception e) {
                    System.out.println("Erro a cancelara a reserva para o voo");
                }
                break;

            case 'Q', 'q': // Quit program
                System.out.println("Terminando o Programa...");
                System.exit(0);

            default: // invalid option
                System.out.println("Opção inválida (H para ajuda)");
                break;
        }

    }

    public static void help() {
        System.out.println("""
                R filename - Lê um ficheiro contendo informações sobre um voo
                P flight_code - exibe o plano das reservas de um voo
                S flight_code class number_seats - acrescenta uma nova reserva a um voo
                C reservation_code - cancela um reserva
                Q - termina o programa
                """);
    }

    // gets a flight from a file
    public static Flight readFromFile(File file) throws IOException {
        Scanner fileReader = new Scanner(file);
        String[] line = fileReader.nextLine().split(":");
        Plane plane;
        if (line.length == 4) { // there's an executive class
            plane = new Plane(line[3], line[2]);
        } else { // there's only a touristic class
            plane = new Plane(line[2]);
        }
        Flight flight = new Flight(line[1], plane);

        // show details of the flight
        flight.showDetails();

        while (fileReader.hasNext()) {
            line = fileReader.nextLine().split(" ");
            Reservation reservation;
            if (line[0].equals("T")) // seats are in the touristic class
                reservation = new Reservation(Integer.parseInt(line[1]), FlightClass.TOURISTIC);
            else // seats are in the executive class
                reservation = new Reservation(Integer.parseInt(line[1]), FlightClass.EXECUTIVE);

            flight.placeReservation(reservation); // place the reservations
        }
        return flight;
    }
}
