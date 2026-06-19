class Seat {
    private String seatNumber;
    private boolean booked;

    Seat(String seatNumber) {
        this.seatNumber = seatNumber;
        this.booked = false;
    }

    String getSeatNumber() {
        return seatNumber;
    }

    boolean isBooked() {
        return booked;
    }

    void setBooked(boolean booked) {
        this.booked = booked;
    }

    void bookSeat() {
        booked = true;
        System.out.println("Seat " + seatNumber + " booked.");
    }
}

class RegularSeat extends Seat {
    RegularSeat(String seatNumber) {
        super(seatNumber);
    }

    @Override
    void bookSeat() {
        setBooked(true);
        System.out.println("Regular seat " + getSeatNumber() + " booked. No extras included.");
    }
}

class PremiumSeat extends Seat {
    private static final double LUXURY_TAX = 5.50;
    private String snackIncluded;

    PremiumSeat(String seatNumber, String snackIncluded) {
        super(seatNumber);
        this.snackIncluded = snackIncluded;
    }

    @Override
    void bookSeat() {
        setBooked(true);
        System.out.println("Premium seat " + getSeatNumber() + " booked with " + snackIncluded + ". Luxury tax: $" + LUXURY_TAX);
    }
}

public class TheaterBooking {
    public static void main(String[] args) {
        Seat[] seats = {
            new RegularSeat("C12"),
            new PremiumSeat("A1", "Popcorn Combo")
        };

        for (Seat seat : seats) {
            seat.bookSeat();
        }
    }
}
