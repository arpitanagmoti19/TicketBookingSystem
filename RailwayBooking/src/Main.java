class TicketBooking {
    private int availableSeats = 2;


    public synchronized void bookTicket(String passengerName) {
        if (availableSeats > 0) {
            System.out.println(passengerName + " booked seat number " + availableSeats);
            availableSeats--;
        } else {
            System.out.println("Sorry, " + passengerName + ". No seats available!");
        }
    }
}

class Passenger extends Thread {
    private TicketBooking bookingSystem;
    private String passengerName;

    Passenger(TicketBooking bookingSystem, String passengerName) {
        this.bookingSystem = bookingSystem;
        this.passengerName = passengerName;
    }

    @Override
    public void run() {
        bookingSystem.bookTicket(passengerName);
    }
}

public class Main {
    public static void main(String[] args) {
        TicketBooking booking = new TicketBooking();

        Passenger p1 = new Passenger(booking, "Arpita");
        Passenger p2 = new Passenger(booking, "Akshay");
        Passenger p3 = new Passenger(booking, "Pradnya");


        p1.start();
        p2.start();
        p3.start();
    }
}
