package Ex2;

import java.util.List;

public interface FlightInterface {
    boolean canPlace(Reservation reservation);
    void placeReservation(Reservation reservation);
    void removeReservation(int reservationNum);
}
