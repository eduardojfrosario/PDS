package Ex2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Plane {
    private List<Integer[]> touristSeats;
    private List<Integer[]> executiveSeats = null;

    public Plane(String tourists, String executives) {
        String[] touristsSize = tourists.split("x");
        String[] executivesSize = executives.split("x");

        this.touristSeats = new ArrayList<>();

        for (int i = 0; i < Integer.parseInt(touristsSize[0]); i++) {
            Integer[] row = new Integer[Integer.parseInt(touristsSize[1])];
            Arrays.fill(row, 0);
            this.touristSeats.add(row);
        }

        this.executiveSeats = new ArrayList<>();

        for (int i = 0; i < Integer.parseInt(executivesSize[0]); i++) {
            Integer[] row = new Integer[Integer.parseInt(executivesSize[1])];
            Arrays.fill(row, 0);
            this.executiveSeats.add(row);
        }

    }


    public Plane(String tourists) {
        String[] touristsSize = tourists.split("x");

        this.touristSeats = new ArrayList<>();

        for (int i = 0; i < Integer.parseInt(touristsSize[0]); i++) {
            Integer[] row = new Integer[Integer.parseInt(touristsSize[1])];
            Arrays.fill(row, 0);
            this.touristSeats.add(row);
        }
    }

    public int getFreeRow(FlightClass fClass) {
        List<Integer[]> seats;
        if (fClass.equals(FlightClass.TOURISTIC))
            seats = this.touristSeats;
        else
            seats = this.executiveSeats;

        List<Integer> freeRows = new ArrayList<Integer>();
        for (int i = 0; i < seats.size(); i++) {
            Integer[] row = seats.get(i);
            if (Arrays.stream(row).allMatch(x -> x == 0))
                return i;
        }
        return -1;
    }

    public int getNumSeats(FlightClass fClass) {
        List<Integer[]> seats;
        if (fClass == FlightClass.TOURISTIC)
            seats = this.touristSeats;
        else
            seats = this.executiveSeats;

        int rows = seats.size();
        int seatsPerRow = seats.get(0).length;
        return rows * seatsPerRow;
    }

    public int getMaxSeatsPerRow() {
        int numT = this.touristSeats.get(0).length;
        int numE = (this.executiveSeats != null) ? this.executiveSeats.get(0).length : 0;
        return Math.max(numT, numE);
    };

    public List<Integer[]> getExecutiveSeats() {
        return executiveSeats;
    }

    public void setExecutiveSeats(List<Integer[]> executiveSeats) {
        this.executiveSeats = executiveSeats;
    }

    public void setTouristSeats(List<Integer[]> touristSeats) {
        this.touristSeats = touristSeats;
    }
    public List<Integer[]> getTouristSeats() {
        return touristSeats;
    }
}
