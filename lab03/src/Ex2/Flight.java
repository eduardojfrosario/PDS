package Ex2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Flight implements FlightInterface {
    private final String code;
    private final Plane plane;
    private final List<Reservation> reservations;

    public Flight(String code, Plane plane) {
        this.code = code;
        this.plane = plane;
        this.reservations = new ArrayList<>();
    }

    public String getCode() {
        return code;
    }

    public Plane getPlane() {
        return plane;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    @Override
    public boolean canPlace(Reservation reservation) {
        int freeSpaces = 0;
        List<Integer[]> seats;

        // get the reservation class
        if (reservation.getFclass() == FlightClass.EXECUTIVE) {
            seats = plane.getExecutiveSeats();
        } else {
            seats = plane.getTouristSeats();
        }

        // if there's no executive class
        if (seats == null) {
            System.out.println("Classe executiva não disponível neste voo");
            return false;
        }
        for (Integer[] row : seats) {
            for (int seat : row) {
                // there's a free seats
                if (seat == 0)
                    freeSpaces++;

                // the number of free seats equals the reservations seats
                if (freeSpaces == reservation.getNumSeats())
                    return true; // can place
            }
        }

        // can't place the reservation
        return false;
    }

    @Override
    public void placeReservation(Reservation reservation) {
        List<Integer[]> seats;
        // checks the reservation class
        if (reservation.getFclass() == FlightClass.TOURISTIC) {
            seats = this.plane.getTouristSeats();
        } else {
            seats = this.plane.getExecutiveSeats();
        }

        int seatsToPlace = reservation.getNumSeats();
        // checks if its possible to place the reservation
        if (canPlace(reservation)) {
            this.reservations.add(reservation);
        } else {
            System.out.println("Não foi possível obter lugares para a reserva: "
                    + reservation.getFclass().getName() + " " + reservation.getNumSeats());
            return;
        }

        int reservationNum = this.reservations.indexOf(reservation) + 1; // number of the reservation
        while (seatsToPlace > 0) { // while every seat isn't placed
            int freeRow = this.plane.getFreeRow(reservation.getFclass());
            Integer[] row;

            // there's a free row
            if (freeRow != -1) {
                row = seats.get(freeRow);
                for (int i = 0; i < row.length; i++) {
                    // put the seats in the row
                    row[i] = reservationNum;
                    seatsToPlace--;

                    // if every seat of the reservation has been placed
                    if (seatsToPlace == 0)
                        break;
                }
                seats.set(freeRow, row);
            } else { // if there isn't a free row
                for (int i = 0; i < seats.size(); i++) {
                    row = seats.get(i);

                    for (int j = 0; j < row.length; j++) {
                        if (row[j] == 0) {
                            row[j] = reservationNum;
                            seatsToPlace--;
                        }

                        // if every seat of the reservation has been placed
                        if (seatsToPlace == 0)
                            break;
                    }
                    seats.set(i, row);

                    // if every seat of the reservation has been placed
                    if (seatsToPlace == 0)
                        break;
                }
            }
        }

        // put the changes in the plane
        if (reservation.getFclass() == FlightClass.TOURISTIC) {
            this.plane.setTouristSeats(seats);
        } else {
            this.plane.setExecutiveSeats(seats);
        }

    }

    public void showDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("Código de voo ").append(this.code).append(". Lugares Disponíveis: ");

        if (this.plane.getExecutiveSeats() != null)
            sb.append(this.plane.getNumSeats(FlightClass.EXECUTIVE)).append(" em classe Executiva; ");

        sb.append(this.plane.getNumSeats(FlightClass.TOURISTIC)).append(" em classe Turística.");
        System.out.println(sb);
    }


    @Override
    public void removeReservation(int reservationNum) {
        Reservation reservation = this.reservations.get(reservationNum);
        this.reservations.remove(reservationNum);
        List<Integer[]> seats;

        seats = this.plane.getTouristSeats();
        // searches the seats that match the reservationNum
        for (int i = 0; i < seats.size(); i++) {
            Integer[] row = seats.get(i);
            for (int j = 0; j < row.length; j++) {
                if (row[j] == reservationNum) {
                    row[j] = 0;
                } else if (row[j] > reservationNum) {
                    // if the reservation number is greater than the removed reduce the number
                    row[j]--;
                }
            }
            seats.set(i, row);
        }

        seats = this.plane.getExecutiveSeats();
        // searches the seats that match the reservationNum
        for (int i = 0; i < seats.size(); i++) {
            Integer[] row = seats.get(i);
            for (int j = 0; j < row.length; j++) {
                if (row[j] == reservationNum) {
                    row[j] = 0;
                } else if (row[j] > reservationNum) {
                    // if the reservation number is greater than the removed reduce the number
                    row[j]--;
                }
            }
            seats.set(i, row);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(" ");

        if (plane.getExecutiveSeats() != null) {
            for (int i = 0; i < plane.getTouristSeats().size() + plane.getExecutiveSeats().size(); i++) {
                String num = String.format("%3d", i + 1);
                sb.append(num);
            }
        } else {
            for (int i = 0; i < plane.getTouristSeats().size(); i++) {
                String num = String.format("%3d", i + 1);
                sb.append(num);
            }
        }
        sb.append("\n");

        int maxSeats = plane.getMaxSeatsPerRow();
        for (int i = 0; i < maxSeats; i++) {
            char col = (char) ('A' + i);
            sb.append(col);

            if (plane.getExecutiveSeats() != null) {
                for (Integer[] row : plane.getExecutiveSeats()) {
                    try {
                        String seat = String.format("%3d", row[i]);
                        sb.append(seat);
                    } catch (Exception e) {
                        sb.append("   ");
                    }

                }
            }

            for (Integer[] row : plane.getTouristSeats()) {
                try {
                    String seat = String.format("%3d", row[i]);
                    sb.append(seat);
                } catch (Exception e) {
                    sb.append("   ");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    // gets the location of the seats of a reservation
    public String getReservationSeats(int reservationNum) {
        StringBuilder sb = new StringBuilder();
        List<Integer[]> seats;
        // print the code of plane and reservation
        sb.append(code).append(":").append(reservationNum).append(" = ");
        List<String> seatNames = new ArrayList<>();
        boolean isExec = false;
        char col;

        seats = this.plane.getExecutiveSeats();
        for (int i = 0; i < seats.size(); i++) {
            Integer[] row = seats.get(i);
            for (int j = 0; j < row.length; j++) {
                // print the reservation seats
                if (row[j] == reservationNum) {
                    col = (char) ('A' + j);
                    String str = String.valueOf(i + 1) + col;
                    seatNames.add(str);
                    isExec = true;
                }
            }
        }

        if (!isExec) {
            // number of rows in the executive seats
            int separator = (this.plane.getExecutiveSeats() != null) ? plane.getExecutiveSeats().size() : 0;
            seats = this.plane.getTouristSeats();
            for (int i = 0; i < seats.size(); i++) {
                Integer[] row = seats.get(i);
                for (int j = 0; j < row.length; j++) {
                    // print the reservation seats
                    if (row[j] == reservationNum) {
                        col = (char) ('A' + j);
                        String str = String.valueOf(i + 1 + separator) + col;
                        seatNames.add(str);
                    }
                }
            }
        }

        for (int i = 0; i < seatNames.size() - 1; i++) {
            sb.append(seatNames.get(i)).append(" | ");
        }
        sb.append(seatNames.get(seatNames.size() - 1));
        return sb.toString();
    }
}
