package Ex2;

public class Reservation {
    private final int numSeats;
    private final FlightClass fclass;

    public Reservation(int num_seats, FlightClass fclass) {
        this.numSeats = num_seats;
        this.fclass = fclass;
    }

    public int getNumSeats() {
        return numSeats;
    }

    public FlightClass getFclass() {
        return fclass;
    }
}
