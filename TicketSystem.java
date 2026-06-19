class Ticket {
    String ticketNumber;
    double price;

    Ticket(String ticketNumber, double price) {
        this.ticketNumber = ticketNumber;
        this.price = price;
    }

    void generateTicket() {
        System.out.println("Ticket #" + ticketNumber + " | Price: $" + price);
    }
}

class BusTicket extends Ticket {
    private String seatNumber;

    BusTicket(String ticketNumber, double price, String seatNumber) {
        super(ticketNumber, price);
        this.seatNumber = seatNumber;
    }

    @Override
    void generateTicket() {
        System.out.println("[Bus] Ticket #" + ticketNumber + " | Seat: " + seatNumber + " | Price: $" + price);
    }
}

class TrainTicket extends Ticket {
    private String coachType;

    TrainTicket(String ticketNumber, double price, String coachType) {
        super(ticketNumber, price);
        this.coachType = coachType;
    }

    @Override
    void generateTicket() {
        System.out.println("[Train] Ticket #" + ticketNumber + " | Coach: " + coachType + " | Price: $" + price);
    }
}

class FlightTicket extends Ticket {
    private String boardingGate;

    FlightTicket(String ticketNumber, double price, String boardingGate) {
        super(ticketNumber, price);
        this.boardingGate = boardingGate;
    }

    @Override
    void generateTicket() {
        System.out.println("[Flight] Ticket #" + ticketNumber + " | Gate: " + boardingGate + " | Price: $" + price);
    }
}

public class TicketSystem {
    public static void main(String[] args) {
        Ticket[] tickets = {
            new BusTicket("BUS-001", 15.50, "12A"),
            new TrainTicket("TRN-002", 45.00, "First Class"),
            new FlightTicket("FLT-003", 230.75, "G14")
        };

        for (Ticket ticket : tickets) {
            ticket.generateTicket();
        }
    }
}
